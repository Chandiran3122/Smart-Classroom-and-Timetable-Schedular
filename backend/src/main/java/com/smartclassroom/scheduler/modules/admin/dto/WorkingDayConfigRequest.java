package com.smartclassroom.scheduler.modules.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

public class WorkingDayConfigRequest {

    @NotBlank(message = "Day of week is required")
    private String dayOfWeek;

    @NotNull(message = "Working day flag is required")
    private Boolean isWorkingDay;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    @NotNull(message = "Lunch start time is required")
    private LocalTime lunchStartTime;

    @NotNull(message = "Lunch end time is required")
    private LocalTime lunchEndTime;

    public WorkingDayConfigRequest() {
    }

    public WorkingDayConfigRequest(String dayOfWeek, Boolean isWorkingDay, LocalTime startTime, LocalTime endTime, LocalTime lunchStartTime, LocalTime lunchEndTime) {
        this.dayOfWeek = dayOfWeek;
        this.isWorkingDay = isWorkingDay;
        this.startTime = startTime;
        this.endTime = endTime;
        this.lunchStartTime = lunchStartTime;
        this.lunchEndTime = lunchEndTime;
    }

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
