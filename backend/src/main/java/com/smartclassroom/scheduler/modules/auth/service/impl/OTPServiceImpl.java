package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.auth.dto.OtpResponse;
import com.smartclassroom.scheduler.modules.auth.entity.OtpType;
import com.smartclassroom.scheduler.modules.auth.entity.OtpVerificationEntity;
import com.smartclassroom.scheduler.modules.auth.repository.OtpVerificationRepository;
import com.smartclassroom.scheduler.modules.auth.service.EmailService;
import com.smartclassroom.scheduler.modules.auth.service.OTPService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OTPServiceImpl implements OTPService {

    private static final int OTP_EXPIRE_MINUTES = 5;
    private static final int MAX_ATTEMPTS = 3;
    private final SecureRandom secureRandom = new SecureRandom();

    private final OtpVerificationRepository otpVerificationRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public OTPServiceImpl(OtpVerificationRepository otpVerificationRepository, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.otpVerificationRepository = otpVerificationRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public String generateAndSendOtp(String userId, String email, String name, OtpType otpType) {
        String rawOtp = String.format("%06d", secureRandom.nextInt(1000000));
        String hashedOtp = passwordEncoder.encode(rawOtp);

        OtpVerificationEntity otpEntity = OtpVerificationEntity.builder()
                .userId(userId)
                .otpCodeHash(hashedOtp)
                .otpType(otpType)
                .expiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRE_MINUTES))
                .verified(false)
                .attemptCount(0)
                .build();

        otpVerificationRepository.save(otpEntity);
        emailService.sendOtpEmail(email, name, rawOtp);
        return rawOtp;
    }

    @Override
    @Transactional
    public OtpResponse verifyOtp(String userId, String otpCode, OtpType otpType) {
        Optional<OtpVerificationEntity> otpOpt = otpVerificationRepository
                .findFirstByUserIdAndOtpTypeAndVerifiedFalseOrderByCreatedAtDesc(userId, otpType);

        if (otpOpt.isEmpty()) {
            throw new BadRequestException("No active OTP found for verification");
        }

        OtpVerificationEntity otp = otpOpt.get();

        if (otp.isExpired()) {
            throw new BadRequestException("OTP has expired. Please request a new OTP.");
        }

        if (otp.getAttemptCount() >= MAX_ATTEMPTS) {
            throw new BadRequestException("Maximum OTP verification attempts exceeded. Request a new OTP.");
        }

        otp.setAttemptCount(otp.getAttemptCount() + 1);

        if (!passwordEncoder.matches(otpCode, otp.getOtpCodeHash())) {
            otpVerificationRepository.save(otp);
            throw new BadRequestException("Invalid OTP code provided. Attempts remaining: " + (MAX_ATTEMPTS - otp.getAttemptCount()));
        }

        otp.setVerified(true);
        otpVerificationRepository.save(otp);

        return new OtpResponse(true, "OTP verified successfully", otp.getId());
    }
}
