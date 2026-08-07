package com.smartclassroom.scheduler.modules.student.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendancePrediction {
    private double predictedPercentage;
    private String trend; // STABLE, IMPROVING, DECLINING
    private String riskLevel; // LOW, MEDIUM, HIGH
}
