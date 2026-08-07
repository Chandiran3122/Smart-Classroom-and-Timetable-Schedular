package com.smartclassroom.scheduler.modules.timetable.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Data
public class TimeSlotRequest {

    @NotNull
    private Integer slotNumber;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    private Integer durationMinutes = 60;

    @NotNull
    private DayOfWeek workingDay;

    private Boolean isBreakSlot = false;
    private Boolean isLunchSlot = false;
    private String status = "ACTIVE";
}
