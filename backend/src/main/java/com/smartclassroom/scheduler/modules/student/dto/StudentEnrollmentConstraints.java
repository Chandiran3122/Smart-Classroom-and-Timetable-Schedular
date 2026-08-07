package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentEnrollmentConstraints {

    private String programId;
    private String semesterId;
    private int maxSemesterCredits;
    private int minSemesterCredits;
    private boolean isPrerequisiteCheckEnforced;
}
