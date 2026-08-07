package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyConstraintModel {

    private String facultyId;
    private FacultyAvailabilityMatrix availabilityMatrix;
    private FacultyWorkloadMatrix workloadMatrix;
    private FacultyPreferenceMatrix preferenceMatrix;
    private boolean isFullyAvailable;
}
