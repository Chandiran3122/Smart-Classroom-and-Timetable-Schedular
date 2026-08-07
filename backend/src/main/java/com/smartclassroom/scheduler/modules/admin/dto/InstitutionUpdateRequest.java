package com.smartclassroom.scheduler.modules.admin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class InstitutionUpdateRequest {

    @NotBlank(message = "Institution name is required")
    private String name;

    @Email(message = "Invalid contact email format")
    private String contactEmail;

    private String contactPhone;
    private String address;
    private String website;
    private String timezone;
    private String locale;
    private String logoUrl;

    public InstitutionUpdateRequest() {
    }

    public InstitutionUpdateRequest(String name, String contactEmail, String contactPhone, String address, String website, String timezone, String locale, String logoUrl) {
        this.name = name;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.address = address;
        this.website = website;
        this.timezone = timezone;
        this.locale = locale;
        this.logoUrl = logoUrl;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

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

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
}
