package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.common.exception.UnauthorizedException;
import com.smartclassroom.scheduler.modules.auth.dto.*;
import com.smartclassroom.scheduler.modules.auth.entity.*;
import com.smartclassroom.scheduler.modules.auth.mapper.AuthMapper;
import com.smartclassroom.scheduler.modules.auth.mapper.UserMapper;
import com.smartclassroom.scheduler.modules.auth.repository.*;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import com.smartclassroom.scheduler.modules.auth.service.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int LOCK_TIME_MINUTES = 30;

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;
    private final RoleRepository roleRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailVerificationTokenRepository emailVerificationTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final OTPService otpService;
    private final EmailService emailService;
    private final LoginHistoryService loginHistoryService;
    private final AuthMapper authMapper;
    private final UserMapper userMapper;

    public AuthServiceImpl(AuthenticationManager authenticationManager, UserRepository userRepository, TenantRepository tenantRepository, RoleRepository roleRepository, PasswordResetTokenRepository passwordResetTokenRepository, EmailVerificationTokenRepository emailVerificationTokenRepository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider, RefreshTokenService refreshTokenService, OTPService otpService, EmailService emailService, LoginHistoryService loginHistoryService, AuthMapper authMapper, UserMapper userMapper) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.tenantRepository = tenantRepository;
        this.roleRepository = roleRepository;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.emailVerificationTokenRepository = emailVerificationTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
        this.refreshTokenService = refreshTokenService;
        this.otpService = otpService;
        this.emailService = emailService;
        this.loginHistoryService = loginHistoryService;
        this.authMapper = authMapper;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public LoginResponse login(LoginRequest loginRequest, HttpServletRequest request) {
        TenantEntity tenant = tenantRepository.findByCode(loginRequest.getTenantCode())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Tenant Code: " + loginRequest.getTenantCode()));

        UserEntity user = userRepository.findByTenantIdAndEmail(tenant.getId(), loginRequest.getEmail())
                .orElse(null);

        if (user != null && !user.isAccountNonLocked()) {
            loginHistoryService.recordLoginFailure(user.getId(), tenant.getId(), "FAILED_LOCKED", "Account is locked", request);
            throw new UnauthorizedException("Account is locked due to multiple failed login attempts. Try again later.");
        }

        if (user != null && Boolean.FALSE.equals(user.getIsActive())) {
            loginHistoryService.recordLoginFailure(user.getId(), tenant.getId(), "FAILED_DISABLED", "Account is disabled", request);
            throw new UnauthorizedException("Account is disabled. Please contact administrator.");
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );

            if (user != null) {
                user.setFailedLoginAttempts(0);
                user.setAccountLockedUntil(null);
                userRepository.save(user);
            }

            String accessToken = tokenProvider.generateAccessToken(authentication, tenant.getId());
            String rawRefreshToken = UUID.randomUUID().toString();
            
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            refreshTokenService.createRefreshToken(userDetails.getId(), rawRefreshToken, 
                    request != null ? request.getRemoteAddr() : "UNKNOWN",
                    request != null ? request.getHeader("User-Agent") : "UNKNOWN");

            loginHistoryService.recordLoginSuccess(userDetails.getId(), tenant.getId(), request);

            UserEntity fullUser = userRepository.findById(userDetails.getId()).orElse(user);
            return authMapper.toLoginResponse(fullUser, accessToken, rawRefreshToken);
        } catch (BadCredentialsException ex) {
            if (user != null) {
                int newAttempts = user.getFailedLoginAttempts() + 1;
                user.setFailedLoginAttempts(newAttempts);
                if (newAttempts >= MAX_FAILED_ATTEMPTS) {
                    user.setStatus(UserStatus.LOCKED);
                    user.setAccountLockedUntil(LocalDateTime.now().plusMinutes(LOCK_TIME_MINUTES));
                }
                userRepository.save(user);
            }
            loginHistoryService.recordLoginFailure(user != null ? user.getId() : null, tenant.getId(), "FAILED_BAD_CREDENTIALS", "Invalid email or password", request);
            throw new UnauthorizedException("Invalid email address or password");
        }
    }

    @Override
    @Transactional
    public UserSummaryDto register(RegisterRequest registerRequest) {
        TenantEntity tenant = tenantRepository.findByCode(registerRequest.getTenantCode())
                .orElseGet(() -> tenantRepository.save(TenantEntity.builder()
                        .name(registerRequest.getTenantCode() + " Org")
                        .code(registerRequest.getTenantCode())
                        .status("ACTIVE")
                        .build()));

        if (userRepository.existsByTenantIdAndEmail(tenant.getId(), registerRequest.getEmail())) {
            throw new BadRequestException("User already exists with email: " + registerRequest.getEmail());
        }

        String roleName = registerRequest.getRole() != null ? registerRequest.getRole().toUpperCase() : "STUDENT";
        RoleEntity role = roleRepository.findByName(roleName)
                .orElseGet(() -> roleRepository.save(RoleEntity.builder()
                        .name(roleName)
                        .description("Default system role " + roleName)
                        .build()));

        UserEntity user = UserEntity.builder()
                .tenantId(tenant.getId())
                .email(registerRequest.getEmail())
                .passwordHash(passwordEncoder.encode(registerRequest.getPassword()))
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .phone(registerRequest.getPhone())
                .isActive(true)
                .status(UserStatus.ACTIVE)
                .roles(Collections.singleton(role))
                .build();

        UserEntity savedUser = userRepository.save(user);

        String verifyToken = UUID.randomUUID().toString();
        emailVerificationTokenRepository.save(EmailVerificationTokenEntity.builder()
                .userId(savedUser.getId())
                .tokenHash(passwordEncoder.encode(verifyToken))
                .expiresAt(LocalDateTime.now().plusHours(24))
                .verified(false)
                .build());

        emailService.sendActivationEmail(savedUser.getEmail(), savedUser.getFirstName(), verifyToken);

        return userMapper.toUserSummaryDto(savedUser);
    }

    @Override
    @Transactional
    public void logout(String accessToken, String refreshToken) {
        if (accessToken != null) {
            tokenProvider.revokeToken(accessToken);
        }
        if (refreshToken != null) {
            refreshTokenService.revokeRefreshToken(refreshToken);
        }
    }

    @Override
    @Transactional
    public RefreshTokenResponse refreshToken(RefreshTokenRequest request) {
        RefreshTokenEntity entity = refreshTokenService.verifyRefreshToken(request.getRefreshToken());
        UserEntity user = userRepository.findById(entity.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found for refresh token"));

        CustomUserDetails userDetails = CustomUserDetails.create(user);
        Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        String newAccessToken = tokenProvider.generateAccessToken(auth, user.getTenantId());
        String newRefreshToken = UUID.randomUUID().toString();

        refreshTokenService.revokeRefreshToken(request.getRefreshToken());
        refreshTokenService.createRefreshToken(user.getId(), newRefreshToken, entity.getIpAddress(), entity.getUserAgent());

        return new RefreshTokenResponse(newAccessToken, newRefreshToken, "Bearer");
    }

    @Override
    @Transactional(readOnly = true)
    public ValidateTokenResponse validateToken(ValidateTokenRequest request) {
        boolean valid = tokenProvider.validateToken(request.getToken());
        if (!valid) {
            return new ValidateTokenResponse(false, null, null, null, Collections.emptyList());
        }

        String userId = tokenProvider.getUserIdFromToken(request.getToken());
        UserEntity user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return new ValidateTokenResponse(false, null, null, null, Collections.emptyList());
        }

        return new ValidateTokenResponse(
                true,
                user.getId(),
                user.getTenantId(),
                user.getEmail(),
                user.getRoles() != null ? user.getRoles().stream().map(RoleEntity::getName).toList() : Collections.emptyList()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        return userMapper.toUserResponse(user);
    }

    @Override
    @Transactional
    public void changePassword(String userId, ChangePasswordRequest request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Current password does not match");
        }

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        refreshTokenService.revokeAllUserTokens(userId);
    }

    @Override
    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        TenantEntity tenant = tenantRepository.findByCode(request.getTenantCode())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Tenant Code: " + request.getTenantCode()));

        UserEntity user = userRepository.findByTenantIdAndEmail(tenant.getId(), request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("No user found with email: " + request.getEmail()));

        String resetToken = UUID.randomUUID().toString();
        passwordResetTokenRepository.save(PasswordResetTokenEntity.builder()
                .userId(user.getId())
                .tokenHash(passwordEncoder.encode(resetToken))
                .expiresAt(LocalDateTime.now().plusHours(2))
                .used(false)
                .build());

        emailService.sendPasswordResetEmail(user.getEmail(), user.getFirstName(), resetToken);
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetTokenEntity tokenEntity = passwordResetTokenRepository.findAll().stream()
                .filter(t -> !t.getUsed() && !t.isExpired() && passwordEncoder.matches(request.getToken(), t.getTokenHash()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Invalid or expired password reset token"));

        UserEntity user = userRepository.findById(tokenEntity.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        tokenEntity.setUsed(true);
        passwordResetTokenRepository.save(tokenEntity);
        refreshTokenService.revokeAllUserTokens(user.getId());
    }

    @Override
    @Transactional
    public OtpResponse verifyOtp(OtpRequest request) {
        return otpService.verifyOtp(request.getUserId(), request.getOtpCode(), request.getOtpType());
    }

    @Override
    @Transactional
    public void resendOtp(String userId, OtpType otpType) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        otpService.generateAndSendOtp(user.getId(), user.getEmail(), user.getFirstName(), otpType);
    }

    @Override
    @Transactional
    public void verifyEmail(VerifyEmailRequest request) {
        EmailVerificationTokenEntity tokenEntity = emailVerificationTokenRepository.findAll().stream()
                .filter(t -> !t.getVerified() && !t.isExpired() && passwordEncoder.matches(request.getToken(), t.getTokenHash()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Invalid or expired email verification token"));

        UserEntity user = userRepository.findById(tokenEntity.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setEmailVerified(true);
        userRepository.save(user);

        tokenEntity.setVerified(true);
        emailVerificationTokenRepository.save(tokenEntity);
    }

    @Override
    @Transactional
    public LoginResponse refreshSession(String userId, String oldRefreshToken, HttpServletRequest request) {
        RefreshTokenResponse refreshed = refreshToken(new RefreshTokenRequest(oldRefreshToken));
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        return authMapper.toLoginResponse(user, refreshed.getToken(), refreshed.getRefreshToken());
    }

    @Override
    @Transactional
    public void invalidateSession(String userId) {
        refreshTokenService.revokeAllUserTokens(userId);
    }
}
