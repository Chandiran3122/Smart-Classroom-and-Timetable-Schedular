package com.smartclassroom.scheduler.modules.admin.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "holidays")
public class HolidayEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(nullable = false)
    private String name;

    @Column(name = "holiday_date", nullable = false)
    private LocalDate holidayDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "holiday_type", nullable = false, length = 50)
    private HolidayType holidayType = HolidayType.NATIONAL;

    @Column(name = "is_recurring", nullable = false)
    private Boolean isRecurring = false;

    @Column(length = 500)
    private String description;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public HolidayEntity() {
    }

    public HolidayEntity(String id, String tenantId, String name, LocalDate holidayDate, HolidayType holidayType, Boolean isRecurring, String description, LocalDateTime createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.holidayDate = holidayDate;
        this.holidayType = holidayType != null ? holidayType : HolidayType.NATIONAL;
        this.isRecurring = isRecurring != null ? isRecurring : false;
        this.description = description;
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

    public static HolidayEntityBuilder builder() {
        return new HolidayEntityBuilder();
    }

    public static class HolidayEntityBuilder {
        private String id;
        private String tenantId;
        private String name;
        private LocalDate holidayDate;
        private HolidayType holidayType = HolidayType.NATIONAL;
        private Boolean isRecurring = false;
        private String description;
        private LocalDateTime createdAt;

        public HolidayEntityBuilder id(String id) { this.id = id; return this; }
        public HolidayEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public HolidayEntityBuilder name(String name) { this.name = name; return this; }
        public HolidayEntityBuilder holidayDate(LocalDate holidayDate) { this.holidayDate = holidayDate; return this; }
        public HolidayEntityBuilder holidayType(HolidayType holidayType) { this.holidayType = holidayType; return this; }
        public HolidayEntityBuilder isRecurring(Boolean isRecurring) { this.isRecurring = isRecurring; return this; }
        public HolidayEntityBuilder description(String description) { this.description = description; return this; }
        public HolidayEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public HolidayEntity build() {
            return new HolidayEntity(id, tenantId, name, holidayDate, holidayType, isRecurring, description, createdAt);
        }
    }
}
