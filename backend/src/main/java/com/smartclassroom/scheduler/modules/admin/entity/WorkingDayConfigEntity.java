package com.smartclassroom.scheduler.modules.admin.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "working_days_config")
public class WorkingDayConfigEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "day_of_week", nullable = false, length = 20)
    private String dayOfWeek; // MONDAY through SUNDAY

    @Column(name = "is_working_day", nullable = false)
    private Boolean isWorkingDay = true;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime = LocalTime.of(8, 0);

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime = LocalTime.of(17, 0);

    @Column(name = "lunch_start_time", nullable = false)
    private LocalTime lunchStartTime = LocalTime.of(12, 0);

    @Column(name = "lunch_end_time", nullable = false)
    private LocalTime lunchEndTime = LocalTime.of(13, 0);

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public WorkingDayConfigEntity() {
    }

    public WorkingDayConfigEntity(String id, String tenantId, String dayOfWeek, Boolean isWorkingDay, LocalTime startTime, LocalTime endTime, LocalTime lunchStartTime, LocalTime lunchEndTime, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.dayOfWeek = dayOfWeek;
        this.isWorkingDay = isWorkingDay != null ? isWorkingDay : true;
        this.startTime = startTime != null ? startTime : LocalTime.of(8, 0);
        this.endTime = endTime != null ? endTime : LocalTime.of(17, 0);
        this.lunchStartTime = lunchStartTime != null ? lunchStartTime : LocalTime.of(12, 0);
        this.lunchEndTime = lunchEndTime != null ? lunchEndTime : LocalTime.of(13, 0);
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

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public Boolean getIsWorkingDay() { return isWorkingDay; }
    public void setIsWorkingDay(Boolean isWorkingDay) { this.isWorkingDay = isWorkingDay; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public LocalTime getLunchStartTime() { return lunchStartTime; }
    public void setLunchStartTime(LocalTime lunchStartTime) { this.lunchStartTime = lunchStartTime; }

    public LocalTime getLunchEndTime() { return lunchEndTime; }
    public void setLunchEndTime(LocalTime lunchEndTime) { this.lunchEndTime = lunchEndTime; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static WorkingDayConfigEntityBuilder builder() {
        return new WorkingDayConfigEntityBuilder();
    }

    public static class WorkingDayConfigEntityBuilder {
        private String id;
        private String tenantId;
        private String dayOfWeek;
        private Boolean isWorkingDay = true;
        private LocalTime startTime = LocalTime.of(8, 0);
        private LocalTime endTime = LocalTime.of(17, 0);
        private LocalTime lunchStartTime = LocalTime.of(12, 0);
        private LocalTime lunchEndTime = LocalTime.of(13, 0);
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public WorkingDayConfigEntityBuilder id(String id) { this.id = id; return this; }
        public WorkingDayConfigEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public WorkingDayConfigEntityBuilder dayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; return this; }
        public WorkingDayConfigEntityBuilder isWorkingDay(Boolean isWorkingDay) { this.isWorkingDay = isWorkingDay; return this; }
        public WorkingDayConfigEntityBuilder startTime(LocalTime startTime) { this.startTime = startTime; return this; }
        public WorkingDayConfigEntityBuilder endTime(LocalTime endTime) { this.endTime = endTime; return this; }
        public WorkingDayConfigEntityBuilder lunchStartTime(LocalTime lunchStartTime) { this.lunchStartTime = lunchStartTime; return this; }
        public WorkingDayConfigEntityBuilder lunchEndTime(LocalTime lunchEndTime) { this.lunchEndTime = lunchEndTime; return this; }
        public WorkingDayConfigEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public WorkingDayConfigEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public WorkingDayConfigEntity build() {
            return new WorkingDayConfigEntity(id, tenantId, dayOfWeek, isWorkingDay, startTime, endTime, lunchStartTime, lunchEndTime, createdAt, updatedAt);
        }
    }
}
