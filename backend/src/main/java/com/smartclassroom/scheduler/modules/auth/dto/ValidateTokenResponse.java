package com.smartclassroom.scheduler.modules.auth.dto;

import java.util.List;

public class ValidateTokenResponse {
    private boolean valid;
    private String userId;
    private String tenantId;
    private String email;
    private List<String> roles;

    public ValidateTokenResponse() {
    }

    public ValidateTokenResponse(boolean valid, String userId, String tenantId, String email, List<String> roles) {
        this.valid = valid;
        this.userId = userId;
        this.tenantId = tenantId;
        this.email = email;
        this.roles = roles;
    }

    public boolean isValid() { return valid; }
    public void setValid(boolean valid) { this.valid = valid; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}
