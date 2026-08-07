package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.EmailVerificationTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationTokenEntity, String> {
    Optional<EmailVerificationTokenEntity> findByTokenHash(String tokenHash);
    void deleteByUserId(String userId);
}
