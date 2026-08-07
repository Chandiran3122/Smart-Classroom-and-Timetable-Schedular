package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.OtpType;
import com.smartclassroom.scheduler.modules.auth.entity.OtpVerificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpVerificationEntity, String> {
    Optional<OtpVerificationEntity> findFirstByUserIdAndOtpTypeAndVerifiedFalseOrderByCreatedAtDesc(String userId, OtpType otpType);
    void deleteByUserId(String userId);
}
