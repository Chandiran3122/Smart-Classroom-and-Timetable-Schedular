package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tenants")
public class TenantEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(unique = true)
    private String domain;

    @Column(nullable = false, length = 30)
    private String status = "ACTIVE";

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "contact_phone", length = 50)
    private String contactPhone;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String website;

    @Column(length = 50)
    private String timezone = "UTC";

    @Column(length = 20)
    private String locale = "en_US";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public TenantEntity() {
    }

    public TenantEntity(String id, String name, String code, String domain, String status, String logoUrl, String contactEmail, String contactPhone, String address, String website, String timezone, String locale, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.domain = domain;
        this.status = status != null ? status : "ACTIVE";
        this.logoUrl = logoUrl;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.address = address;
        this.website = website;
        this.timezone = timezone != null ? timezone : "UTC";
        this.locale = locale != null ? locale : "en_US";
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getTimezone() { return timezone; }
    public void setTimezone(String timezone) { this.timezone = timezone; }

    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static TenantEntityBuilder builder() {
        return new TenantEntityBuilder();
    }

    public static class TenantEntityBuilder {
        private String id;
        private String name;
        private String code;
        private String domain;
        private String status = "ACTIVE";
        private String logoUrl;
        private String contactEmail;
        private String contactPhone;
        private String address;
        private String website;
        private String timezone = "UTC";
        private String locale = "en_US";
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public TenantEntityBuilder id(String id) { this.id = id; return this; }
        public TenantEntityBuilder name(String name) { this.name = name; return this; }
        public TenantEntityBuilder code(String code) { this.code = code; return this; }
        public TenantEntityBuilder domain(String domain) { this.domain = domain; return this; }
        public TenantEntityBuilder status(String status) { this.status = status; return this; }
        public TenantEntityBuilder logoUrl(String logoUrl) { this.logoUrl = logoUrl; return this; }
        public TenantEntityBuilder contactEmail(String contactEmail) { this.contactEmail = contactEmail; return this; }
        public TenantEntityBuilder contactPhone(String contactPhone) { this.contactPhone = contactPhone; return this; }
        public TenantEntityBuilder address(String address) { this.address = address; return this; }
        public TenantEntityBuilder website(String website) { this.website = website; return this; }
        public TenantEntityBuilder timezone(String timezone) { this.timezone = timezone; return this; }
        public TenantEntityBuilder locale(String locale) { this.locale = locale; return this; }
        public TenantEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public TenantEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public TenantEntity build() {
            return new TenantEntity(id, name, code, domain, status, logoUrl, contactEmail, contactPhone, address, website, timezone, locale, createdAt, updatedAt);
        }
    }
}
