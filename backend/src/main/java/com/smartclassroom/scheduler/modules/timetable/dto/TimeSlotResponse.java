package com.smartclassroom.scheduler.modules.timetable.dto;

import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Data
public class TimeSlotResponse {

    private String id;
    private String tenantId;
    private Integer slotNumber;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer durationMinutes;
    private DayOfWeek workingDay;
    private Boolean isBreakSlot;
    private Boolean isLunchSlot;
    private String status;
}
