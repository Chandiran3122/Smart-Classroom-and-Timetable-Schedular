package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_verification_tokens")
public class EmailVerificationTokenEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "token_hash", nullable = false, unique = true)
    private String tokenHash;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    private Boolean verified = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public EmailVerificationTokenEntity() {
    }

    public EmailVerificationTokenEntity(String id, String userId, String tokenHash, LocalDateTime expiresAt, Boolean verified, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.verified = verified != null ? verified : false;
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

    public String getTokenHash() { return tokenHash; }
    public void setTokenHash(String tokenHash) { this.tokenHash = tokenHash; }

    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    public static EmailVerificationTokenEntityBuilder builder() {
        return new EmailVerificationTokenEntityBuilder();
    }

    public static class EmailVerificationTokenEntityBuilder {
        private String id;
        private String userId;
        private String tokenHash;
        private LocalDateTime expiresAt;
        private Boolean verified = false;
        private LocalDateTime createdAt;

        public EmailVerificationTokenEntityBuilder id(String id) { this.id = id; return this; }
        public EmailVerificationTokenEntityBuilder userId(String userId) { this.userId = userId; return this; }
        public EmailVerificationTokenEntityBuilder tokenHash(String tokenHash) { this.tokenHash = tokenHash; return this; }
        public EmailVerificationTokenEntityBuilder expiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; return this; }
        public EmailVerificationTokenEntityBuilder verified(Boolean verified) { this.verified = verified; return this; }
        public EmailVerificationTokenEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public EmailVerificationTokenEntity build() {
            return new EmailVerificationTokenEntity(id, userId, tokenHash, expiresAt, verified, createdAt);
        }
    }
}
