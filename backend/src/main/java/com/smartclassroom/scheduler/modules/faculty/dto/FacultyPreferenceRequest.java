package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TimeSlotPreference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyPreferenceRequest {

    private TimeSlotPreference preferredShift;
    private Integer maxConsecutiveClasses;
    private Integer maxDailyClasses;
    private Integer maxContinuousHours;
    private String preferredBreakTimeJson;
    private String preferredClassroomTypesJson;
    private String preferredLaboratoryTypesJson;
}
