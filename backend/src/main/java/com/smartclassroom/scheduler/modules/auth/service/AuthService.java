package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.dto.*;
import com.smartclassroom.scheduler.modules.auth.entity.OtpType;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest, HttpServletRequest request);
    UserSummaryDto register(RegisterRequest registerRequest);
    void logout(String accessToken, String refreshToken);
    RefreshTokenResponse refreshToken(RefreshTokenRequest request);
    ValidateTokenResponse validateToken(ValidateTokenRequest request);
    UserResponse getCurrentUser(String userId);
    void changePassword(String userId, ChangePasswordRequest request);
    void forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
    OtpResponse verifyOtp(OtpRequest request);
    void resendOtp(String userId, OtpType otpType);
    void verifyEmail(VerifyEmailRequest request);
    LoginResponse refreshSession(String userId, String oldRefreshToken, HttpServletRequest request);
    void invalidateSession(String userId);
}
