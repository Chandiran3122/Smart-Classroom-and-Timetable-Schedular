package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.admin.entity.HolidayType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class HolidayResponse {
    private String id;
    private String tenantId;
    private String name;
    private LocalDate holidayDate;
    private HolidayType holidayType;
    private Boolean isRecurring;
    private String description;
    private LocalDateTime createdAt;

    public HolidayResponse() {
    }

    public HolidayResponse(String id, String tenantId, String name, LocalDate holidayDate, HolidayType holidayType, Boolean isRecurring, String description, LocalDateTime createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.holidayDate = holidayDate;
        this.holidayType = holidayType;
        this.isRecurring = isRecurring;
        this.description = description;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getHolidayDate() { return holidayDate; }
    public void setHolidayDate(LocalDate holidayDate) { this.holidayDate = holidayDate; }

    public HolidayType getHolidayType() { return holidayType; }
    public void setHolidayType(HolidayType holidayType) { this.holidayType = holidayType; }

    public Boolean getIsRecurring() { return isRecurring; }
    public void setIsRecurring(Boolean isRecurring) { this.isRecurring = isRecurring; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
