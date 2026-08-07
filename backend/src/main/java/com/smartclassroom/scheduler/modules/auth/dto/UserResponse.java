package com.smartclassroom.scheduler.modules.auth.dto;

import com.smartclassroom.scheduler.modules.auth.entity.UserStatus;

import java.time.LocalDateTime;
import java.util.List;

public class UserResponse {
    private String id;
    private String tenantId;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private String avatarUrl;
    private Boolean isActive;
    private UserStatus status;
    private Boolean emailVerified;
    private List<RoleResponse> roles;
    private LocalDateTime createdAt;

    public UserResponse() {
    }

    public UserResponse(String id, String tenantId, String email, String firstName, String lastName, String phone, String avatarUrl, Boolean isActive, UserStatus status, Boolean emailVerified, List<RoleResponse> roles, LocalDateTime createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.avatarUrl = avatarUrl;
        this.isActive = isActive;
        this.status = status;
        this.emailVerified = emailVerified;
        this.roles = roles;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public UserStatus getStatus() { return status; }
    public void setStatus(UserStatus status) { this.status = status; }

    public Boolean getEmailVerified() { return emailVerified; }
    public void setEmailVerified(Boolean emailVerified) { this.emailVerified = emailVerified; }

    public List<RoleResponse> getRoles() { return roles; }
    public void setRoles(List<RoleResponse> roles) { this.roles = roles; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
