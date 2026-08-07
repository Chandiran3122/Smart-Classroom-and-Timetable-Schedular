package com.smartclassroom.scheduler.modules.admin.dto;

import java.time.LocalDateTime;

public class InstitutionResponse {
    private String id;
    private String name;
    private String code;
    private String domain;
    private String status;
    private String logoUrl;
    private String contactEmail;
    private String contactPhone;
    private String address;
    private String website;
    private String timezone;
    private String locale;
    private LocalDateTime createdAt;

    public InstitutionResponse() {
    }

    public InstitutionResponse(String id, String name, String code, String domain, String status, String logoUrl, String contactEmail, String contactPhone, String address, String website, String timezone, String locale, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.domain = domain;
        this.status = status;
        this.logoUrl = logoUrl;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.address = address;
        this.website = website;
        this.timezone = timezone;
        this.locale = locale;
        this.createdAt = createdAt;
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
}
