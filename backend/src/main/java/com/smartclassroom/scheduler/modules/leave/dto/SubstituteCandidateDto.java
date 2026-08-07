package com.smartclassroom.scheduler.modules.leave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubstituteCandidateDto {

    private String facultyId;
    private String facultyName;
    private String departmentId;
    private boolean isQualifiedForSubject;
    private boolean isAvailableInSlot;
    private int currentWeeklyWorkloadHours;
    private double suitabilityScore;
}
