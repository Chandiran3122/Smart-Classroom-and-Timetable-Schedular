package com.smartclassroom.scheduler.modules.auth.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.dto.*;
import com.smartclassroom.scheduler.modules.auth.entity.OtpType;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication & IAM", description = "Enterprise Authentication, Token Management, Password Security, and OTP APIs")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user and issue JWT Access and Refresh Tokens")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        LoginResponse response = authService.login(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.success(response, "User authenticated successfully", null));
    }

    @PostMapping("/register")
    @Operation(summary = "Register new user account")
    public ResponseEntity<ApiResponse<UserSummaryDto>> register(@Valid @RequestBody RegisterRequest request) {
        UserSummaryDto response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "User registered successfully", null));
    }

    @PostMapping("/logout")
    @Operation(summary = "Invalidate active Access Token and Refresh Token")
    public ResponseEntity<ApiResponse<Void>> logout(
            @RequestHeader(name = "Authorization", required = false) String authHeader,
            @RequestBody(required = false) RefreshTokenRequest refreshRequest) {
        String accessToken = (authHeader != null && authHeader.startsWith("Bearer ")) ? authHeader.substring(7) : null;
        String refreshToken = refreshRequest != null ? refreshRequest.getRefreshToken() : null;
        authService.logout(accessToken, refreshToken);
        return ResponseEntity.ok(ApiResponse.success(null, "User logged out successfully", null));
    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Renew Access Token using a valid Refresh Token")
    public ResponseEntity<ApiResponse<RefreshTokenResponse>> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        RefreshTokenResponse response = authService.refreshToken(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Token renewed successfully", null));
    }

    @PostMapping("/validate-token")
    @Operation(summary = "Validate JWT token signature and expiration")
    public ResponseEntity<ApiResponse<ValidateTokenResponse>> validateToken(@Valid @RequestBody ValidateTokenRequest request) {
        ValidateTokenResponse response = authService.validateToken(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Token validation completed", null));
    }

    @GetMapping("/me")
    @Operation(summary = "Get current authenticated user profile")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(@AuthenticationPrincipal CustomUserDetails userDetails) {
        UserResponse response = authService.getCurrentUser(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Current user profile fetched", null));
    }

    @PostMapping("/change-password")
    @Operation(summary = "Change user password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(null, "Password changed successfully", null));
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "Initiate password reset via email token")
    public ResponseEntity<ApiResponse<Void>> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.forgotPassword(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Password reset instructions sent to email", null));
    }

    @PostMapping("/reset-password")
    @Operation(summary = "Reset password using valid reset token")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Password reset successfully", null));
    }

    @PostMapping("/verify-otp")
    @Operation(summary = "Verify OTP code")
    public ResponseEntity<ApiResponse<OtpResponse>> verifyOtp(@Valid @RequestBody OtpRequest request) {
        OtpResponse response = authService.verifyOtp(request);
        return ResponseEntity.ok(ApiResponse.success(response, "OTP verified successfully", null));
    }

    @PostMapping("/resend-otp")
    @Operation(summary = "Resend OTP code to user")
    public ResponseEntity<ApiResponse<Void>> resendOtp(
            @RequestParam String userId,
            @RequestParam(defaultValue = "LOGIN") OtpType otpType) {
        authService.resendOtp(userId, otpType);
        return ResponseEntity.ok(ApiResponse.success(null, "OTP resent successfully", null));
    }

    @PostMapping("/verify-email")
    @Operation(summary = "Verify user email using activation token")
    public ResponseEntity<ApiResponse<Void>> verifyEmail(@Valid @RequestBody VerifyEmailRequest request) {
        authService.verifyEmail(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Email verified successfully", null));
    }

    @PostMapping("/refresh-session")
    @Operation(summary = "Refresh active session and issue new credentials")
    public ResponseEntity<ApiResponse<LoginResponse>> refreshSession(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RefreshTokenRequest request,
            HttpServletRequest httpRequest) {
        LoginResponse response = authService.refreshSession(userDetails.getId(), request.getRefreshToken(), httpRequest);
        return ResponseEntity.ok(ApiResponse.success(response, "Session refreshed successfully", null));
    }

    @PostMapping("/invalidate-session")
    @Operation(summary = "Invalidate all active sessions for current user")
    public ResponseEntity<ApiResponse<Void>> invalidateSession(@AuthenticationPrincipal CustomUserDetails userDetails) {
        authService.invalidateSession(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "All active sessions invalidated", null));
    }
}
