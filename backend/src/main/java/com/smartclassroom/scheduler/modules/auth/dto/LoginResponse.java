package com.smartclassroom.scheduler.modules.auth.dto;

import java.util.List;

public class LoginResponse {
    private String token;
    private String refreshToken;
    private String tokenType = "Bearer";
    private String userId;
    private String tenantId;
    private String email;
    private String firstName;
    private String lastName;
    private List<String> roles;
    private List<String> permissions;

    public LoginResponse() {
    }

    public LoginResponse(String token, String refreshToken, String tokenType, String userId, String tenantId, String email, String firstName, String lastName, List<String> roles, List<String> permissions) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType != null ? tokenType : "Bearer";
        this.userId = userId;
        this.tenantId = tenantId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.roles = roles;
        this.permissions = permissions;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public List<String> getPermissions() { return permissions; }
    public void setPermissions(List<String> permissions) { this.permissions = permissions; }

    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public static class LoginResponseBuilder {
        private String token;
        private String refreshToken;
        private String tokenType = "Bearer";
        private String userId;
        private String tenantId;
        private String email;
        private String firstName;
        private String lastName;
        private List<String> roles;
        private List<String> permissions;

        public LoginResponseBuilder token(String token) { this.token = token; return this; }
        public LoginResponseBuilder refreshToken(String refreshToken) { this.refreshToken = refreshToken; return this; }
        public LoginResponseBuilder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
        public LoginResponseBuilder userId(String userId) { this.userId = userId; return this; }
        public LoginResponseBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public LoginResponseBuilder email(String email) { this.email = email; return this; }
        public LoginResponseBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public LoginResponseBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public LoginResponseBuilder roles(List<String> roles) { this.roles = roles; return this; }
        public LoginResponseBuilder permissions(List<String> permissions) { this.permissions = permissions; return this; }

        public LoginResponse build() {
            return new LoginResponse(token, refreshToken, tokenType, userId, tenantId, email, firstName, lastName, roles, permissions);
        }
    }
}
