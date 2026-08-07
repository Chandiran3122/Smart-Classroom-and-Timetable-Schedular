package com.smartclassroom.scheduler.modules.auth.service;

public interface EmailService {
    void sendActivationEmail(String toEmail, String name, String token);
    void sendPasswordResetEmail(String toEmail, String name, String token);
    void sendOtpEmail(String toEmail, String name, String otpCode);
}
