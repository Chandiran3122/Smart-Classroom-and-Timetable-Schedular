package com.smartclassroom.scheduler.modules.faculty.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceRiskAlert {
    private String studentId;
    private String studentName;
    private String subjectCode;
    private double currentPercentage;
    private String riskLevel; // LOW, MEDIUM, HIGH
    private String message;
}
