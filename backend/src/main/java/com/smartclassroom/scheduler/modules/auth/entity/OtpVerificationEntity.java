package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "otp_verifications")
public class OtpVerificationEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "otp_code_hash", nullable = false)
    private String otpCodeHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "otp_type", nullable = false, length = 50)
    private OtpType otpType = OtpType.LOGIN;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    private Boolean verified = false;

    @Column(name = "attempt_count", nullable = false)
    private Integer attemptCount = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public OtpVerificationEntity() {
    }

    public OtpVerificationEntity(String id, String userId, String otpCodeHash, OtpType otpType, LocalDateTime expiresAt, Boolean verified, Integer attemptCount, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.otpCodeHash = otpCodeHash;
        this.otpType = otpType != null ? otpType : OtpType.LOGIN;
        this.expiresAt = expiresAt;
        this.verified = verified != null ? verified : false;
        this.attemptCount = attemptCount != null ? attemptCount : 0;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getOtpCodeHash() { return otpCodeHash; }
    public void setOtpCodeHash(String otpCodeHash) { this.otpCodeHash = otpCodeHash; }

    public OtpType getOtpType() { return otpType; }
    public void setOtpType(OtpType otpType) { this.otpType = otpType; }

    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public Integer getAttemptCount() { return attemptCount; }
    public void setAttemptCount(Integer attemptCount) { this.attemptCount = attemptCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    public static OtpVerificationEntityBuilder builder() {
        return new OtpVerificationEntityBuilder();
    }

    public static class OtpVerificationEntityBuilder {
        private String id;
        private String userId;
        private String otpCodeHash;
        private OtpType otpType = OtpType.LOGIN;
        private LocalDateTime expiresAt;
        private Boolean verified = false;
        private Integer attemptCount = 0;
        private LocalDateTime createdAt;

        public OtpVerificationEntityBuilder id(String id) { this.id = id; return this; }
        public OtpVerificationEntityBuilder userId(String userId) { this.userId = userId; return this; }
        public OtpVerificationEntityBuilder otpCodeHash(String otpCodeHash) { this.otpCodeHash = otpCodeHash; return this; }
        public OtpVerificationEntityBuilder otpType(OtpType otpType) { this.otpType = otpType; return this; }
        public OtpVerificationEntityBuilder expiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; return this; }
        public OtpVerificationEntityBuilder verified(Boolean verified) { this.verified = verified; return this; }
        public OtpVerificationEntityBuilder attemptCount(Integer attemptCount) { this.attemptCount = attemptCount; return this; }
        public OtpVerificationEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public OtpVerificationEntity build() {
            return new OtpVerificationEntity(id, userId, otpCodeHash, otpType, expiresAt, verified, attemptCount, createdAt);
        }
    }
}
