package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "login_history")
public class LoginHistoryEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "user_id", length = 36)
    private String userId;

    @Column(name = "tenant_id", length = 36)
    private String tenantId;

    @Column(name = "login_time", nullable = false)
    private LocalDateTime loginTime;

    @Column(name = "logout_time")
    private LocalDateTime logoutTime;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Column(length = 100)
    private String browser;

    @Column(name = "operating_system", length = 100)
    private String operatingSystem;

    @Column(length = 100)
    private String device;

    @Column(nullable = false, length = 30)
    private String status; // SUCCESS, FAILED_BAD_CREDENTIALS, FAILED_LOCKED, FAILED_DISABLED

    @Column(name = "failure_reason")
    private String failureReason;

    public LoginHistoryEntity() {
    }

    public LoginHistoryEntity(String id, String userId, String tenantId, LocalDateTime loginTime, LocalDateTime logoutTime, String ipAddress, String browser, String operatingSystem, String device, String status, String failureReason) {
        this.id = id;
        this.userId = userId;
        this.tenantId = tenantId;
        this.loginTime = loginTime != null ? loginTime : LocalDateTime.now();
        this.logoutTime = logoutTime;
        this.ipAddress = ipAddress;
        this.browser = browser;
        this.operatingSystem = operatingSystem;
        this.device = device;
        this.status = status;
        this.failureReason = failureReason;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        if (loginTime == null) {
            loginTime = LocalDateTime.now();
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public LocalDateTime getLoginTime() { return loginTime; }
    public void setLoginTime(LocalDateTime loginTime) { this.loginTime = loginTime; }

    public LocalDateTime getLogoutTime() { return logoutTime; }
    public void setLogoutTime(LocalDateTime logoutTime) { this.logoutTime = logoutTime; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getBrowser() { return browser; }
    public void setBrowser(String browser) { this.browser = browser; }

    public String getOperatingSystem() { return operatingSystem; }
    public void setOperatingSystem(String operatingSystem) { this.operatingSystem = operatingSystem; }

    public String getDevice() { return device; }
    public void setDevice(String device) { this.device = device; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }

    public static LoginHistoryEntityBuilder builder() {
        return new LoginHistoryEntityBuilder();
    }

    public static class LoginHistoryEntityBuilder {
        private String id;
        private String userId;
        private String tenantId;
        private LocalDateTime loginTime;
        private LocalDateTime logoutTime;
        private String ipAddress;
        private String browser;
        private String operatingSystem;
        private String device;
        private String status;
        private String failureReason;

        public LoginHistoryEntityBuilder id(String id) { this.id = id; return this; }
        public LoginHistoryEntityBuilder userId(String userId) { this.userId = userId; return this; }
        public LoginHistoryEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public LoginHistoryEntityBuilder loginTime(LocalDateTime loginTime) { this.loginTime = loginTime; return this; }
        public LoginHistoryEntityBuilder logoutTime(LocalDateTime logoutTime) { this.logoutTime = logoutTime; return this; }
        public LoginHistoryEntityBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public LoginHistoryEntityBuilder browser(String browser) { this.browser = browser; return this; }
        public LoginHistoryEntityBuilder operatingSystem(String operatingSystem) { this.operatingSystem = operatingSystem; return this; }
        public LoginHistoryEntityBuilder device(String device) { this.device = device; return this; }
        public LoginHistoryEntityBuilder status(String status) { this.status = status; return this; }
        public LoginHistoryEntityBuilder failureReason(String failureReason) { this.failureReason = failureReason; return this; }

        public LoginHistoryEntity build() {
            return new LoginHistoryEntity(id, userId, tenantId, loginTime, logoutTime, ipAddress, browser, operatingSystem, device, status, failureReason);
        }
    }
}
