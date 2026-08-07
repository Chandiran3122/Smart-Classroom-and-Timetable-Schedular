package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.AvailabilityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyAvailabilityResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private AvailabilityType availabilityType;
    private Boolean isRecurring;
    private LocalDate specificDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
