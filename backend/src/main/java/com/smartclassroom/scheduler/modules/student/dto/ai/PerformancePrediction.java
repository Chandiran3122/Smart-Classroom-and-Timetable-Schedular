package com.smartclassroom.scheduler.modules.student.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformancePrediction {
    private double predictedGPA;
    private boolean riskOfFailure;
    private List<String> factors; // e.g., ["Low attendance in CS101", "Missing assignments"]
}
