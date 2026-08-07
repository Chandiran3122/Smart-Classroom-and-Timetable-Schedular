package com.smartclassroom.scheduler.modules.auth.dto;

import com.smartclassroom.scheduler.modules.auth.entity.OtpType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OtpRequest {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "OTP code is required")
    private String otpCode;

    @NotNull(message = "OTP type is required")
    private OtpType otpType;

    public OtpRequest() {
    }

    public OtpRequest(String userId, String otpCode, OtpType otpType) {
        this.userId = userId;
        this.otpCode = otpCode;
        this.otpType = otpType;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getOtpCode() { return otpCode; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }

    public OtpType getOtpType() { return otpType; }
    public void setOtpType(OtpType otpType) { this.otpType = otpType; }
}
