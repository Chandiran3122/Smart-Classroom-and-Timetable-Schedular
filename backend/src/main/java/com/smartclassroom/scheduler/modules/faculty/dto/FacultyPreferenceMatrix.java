package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TimeSlotPreference;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyPreferenceMatrix {

    private String facultyId;
    private TimeSlotPreference preferredShift;
    private int maxConsecutiveClasses;
    private int maxDailyClasses;
    private int maxContinuousHours;
    private List<String> preferredClassroomTypes;
    private List<String> preferredLaboratoryTypes;
}
