package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TimeSlotPreference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyPreferenceResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private TimeSlotPreference preferredShift;
    private Integer maxConsecutiveClasses;
    private Integer maxDailyClasses;
    private Integer maxContinuousHours;
    private String preferredBreakTimeJson;
    private String preferredClassroomTypesJson;
    private String preferredLaboratoryTypesJson;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
