package com.smartclassroom.scheduler.modules.admin.dto;

import java.time.LocalTime;

public class WorkingDayConfigResponse {
    private String id;
    private String tenantId;
    private String dayOfWeek;
    private Boolean isWorkingDay;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalTime lunchStartTime;
    private LocalTime lunchEndTime;

    public WorkingDayConfigResponse() {
    }

    public WorkingDayConfigResponse(String id, String tenantId, String dayOfWeek, Boolean isWorkingDay, LocalTime startTime, LocalTime endTime, LocalTime lunchStartTime, LocalTime lunchEndTime) {
        this.id = id;
        this.tenantId = tenantId;
        this.dayOfWeek = dayOfWeek;
        this.isWorkingDay = isWorkingDay;
        this.startTime = startTime;
        this.endTime = endTime;
        this.lunchStartTime = lunchStartTime;
        this.lunchEndTime = lunchEndTime;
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
}
