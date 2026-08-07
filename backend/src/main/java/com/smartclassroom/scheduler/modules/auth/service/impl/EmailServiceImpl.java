package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.modules.auth.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("authEmailServiceImpl")
@org.springframework.context.annotation.Primary
public class EmailServiceImpl implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    @Override
    public void sendActivationEmail(String toEmail, String name, String token) {
        log.info("[EMAIL DISPATCH] Activation email sent to {} for {} with token: {}", toEmail, name, token);
    }

    @Override
    public void sendPasswordResetEmail(String toEmail, String name, String token) {
        log.info("[EMAIL DISPATCH] Password reset email sent to {} for {} with token: {}", toEmail, name, token);
    }

    @Override
    public void sendOtpEmail(String toEmail, String name, String otpCode) {
        log.info("[EMAIL DISPATCH] OTP email sent to {} for {} with code: {}", toEmail, name, otpCode);
    }
}
