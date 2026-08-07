package com.smartclassroom.scheduler.modules.auth.dto;

import java.util.List;

public class UserSummaryDto {
    private String id;
    private String tenantId;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private String avatarUrl;
    private List<String> roles;

    public UserSummaryDto() {
    }

    public UserSummaryDto(String id, String tenantId, String email, String firstName, String lastName, String phone, String avatarUrl, List<String> roles) {
        this.id = id;
        this.tenantId = tenantId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.avatarUrl = avatarUrl;
        this.roles = roles;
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

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public static UserSummaryDtoBuilder builder() {
        return new UserSummaryDtoBuilder();
    }

    public static class UserSummaryDtoBuilder {
        private String id;
        private String tenantId;
        private String email;
        private String firstName;
        private String lastName;
        private String phone;
        private String avatarUrl;
        private List<String> roles;

        public UserSummaryDtoBuilder id(String id) { this.id = id; return this; }
        public UserSummaryDtoBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public UserSummaryDtoBuilder email(String email) { this.email = email; return this; }
        public UserSummaryDtoBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public UserSummaryDtoBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public UserSummaryDtoBuilder phone(String phone) { this.phone = phone; return this; }
        public UserSummaryDtoBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public UserSummaryDtoBuilder roles(List<String> roles) { this.roles = roles; return this; }

        public UserSummaryDto build() {
            return new UserSummaryDto(id, tenantId, email, firstName, lastName, phone, avatarUrl, roles);
        }
    }
}
