package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.dto.OtpResponse;
import com.smartclassroom.scheduler.modules.auth.entity.OtpType;

public interface OTPService {
    String generateAndSendOtp(String userId, String email, String name, OtpType otpType);
    OtpResponse verifyOtp(String userId, String otpCode, OtpType otpType);
}
