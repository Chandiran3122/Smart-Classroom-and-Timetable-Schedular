package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.UnauthorizedException;
import com.smartclassroom.scheduler.modules.auth.dto.LoginRequest;
import com.smartclassroom.scheduler.modules.auth.dto.LoginResponse;
import com.smartclassroom.scheduler.modules.auth.entity.RoleEntity;
import com.smartclassroom.scheduler.modules.auth.entity.TenantEntity;
import com.smartclassroom.scheduler.modules.auth.entity.UserEntity;
import com.smartclassroom.scheduler.modules.auth.entity.UserStatus;
import com.smartclassroom.scheduler.modules.auth.mapper.AuthMapper;
import com.smartclassroom.scheduler.modules.auth.mapper.UserMapper;
import com.smartclassroom.scheduler.modules.auth.repository.TenantRepository;
import com.smartclassroom.scheduler.modules.auth.repository.UserRepository;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import com.smartclassroom.scheduler.modules.auth.service.EmailService;
import com.smartclassroom.scheduler.modules.auth.service.LoginHistoryService;
import com.smartclassroom.scheduler.modules.auth.service.OTPService;
import com.smartclassroom.scheduler.modules.auth.service.RefreshTokenService;
import com.smartclassroom.scheduler.modules.auth.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @InjectMocks
    private AuthServiceImpl authService;

    @Mock private AuthenticationManager authenticationManager;
    @Mock private UserRepository userRepository;
    @Mock private TenantRepository tenantRepository;
    @Mock private JwtTokenProvider tokenProvider;
    @Mock private RefreshTokenService refreshTokenService;
    @Mock private LoginHistoryService loginHistoryService;
    @Mock private AuthMapper authMapper;
    @Mock private UserMapper userMapper;
    @Mock private OTPService otpService;
    @Mock private EmailService emailService;

    private TenantEntity tenant;
    private UserEntity user;

    @BeforeEach
    void setUp() {
        tenant = TenantEntity.builder()
                .id("tenant-123")
                .name("Test University")
                .code("TEST_UNI")
                .status("ACTIVE")
                .build();

        RoleEntity role = RoleEntity.builder()
                .id("role-1")
                .name("FACULTY")
                .build();

        user = UserEntity.builder()
                .id("user-123")
                .tenantId("tenant-123")
                .email("faculty@university.edu")
                .passwordHash("hashedpassword")
                .firstName("John")
                .lastName("Doe")
                .isActive(true)
                .status(UserStatus.ACTIVE)
                .roles(Set.of(role))
                .build();
    }

    @Test
    @DisplayName("Should successfully authenticate user with valid credentials")
    void shouldLoginSuccessfully() {
        LoginRequest request = new LoginRequest("TEST_UNI", "faculty@university.edu", "password123");

        when(tenantRepository.findByCode("TEST_UNI")).thenReturn(Optional.of(tenant));
        when(userRepository.findByTenantIdAndEmail("tenant-123", "faculty@university.edu")).thenReturn(Optional.of(user));
        
        CustomUserDetails userDetails = CustomUserDetails.create(user);
        Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        when(authenticationManager.authenticate(any())).thenReturn(auth);
        when(tokenProvider.generateAccessToken(any(), eq("tenant-123"))).thenReturn("access.jwt.token");
        when(userRepository.findById("user-123")).thenReturn(Optional.of(user));

        LoginResponse mockResponse = LoginResponse.builder()
                .token("access.jwt.token")
                .refreshToken("raw-refresh-token")
                .userId("user-123")
                .build();
        when(authMapper.toLoginResponse(any(), any(), any())).thenReturn(mockResponse);

        LoginResponse response = authService.login(request, null);

        assertNotNull(response);
        assertEquals("access.jwt.token", response.getToken());
        verify(loginHistoryService).recordLoginSuccess(eq("user-123"), eq("tenant-123"), any());
    }

    @Test
    @DisplayName("Should throw UnauthorizedException on invalid credentials")
    void shouldThrowUnauthorizedOnBadCredentials() {
        LoginRequest request = new LoginRequest("TEST_UNI", "faculty@university.edu", "wrongpassword");

        when(tenantRepository.findByCode("TEST_UNI")).thenReturn(Optional.of(tenant));
        when(userRepository.findByTenantIdAndEmail("tenant-123", "faculty@university.edu")).thenReturn(Optional.of(user));
        when(authenticationManager.authenticate(any())).thenThrow(new BadCredentialsException("Bad credentials"));

        assertThrows(UnauthorizedException.class, () -> authService.login(request, null));
        verify(loginHistoryService).recordLoginFailure(eq("user-123"), eq("tenant-123"), eq("FAILED_BAD_CREDENTIALS"), any(), any());
    }
}
