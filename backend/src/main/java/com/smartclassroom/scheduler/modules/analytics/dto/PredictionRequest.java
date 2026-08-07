package com.smartclassroom.scheduler.modules.analytics.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Request DTO for executing a predictive forecast.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionRequest {

    @NotBlank(message = "Target type is required")
    private String targetType; // STUDENT_PERFORMANCE, ATTENDANCE, DROPOUT_RISK, WORKLOAD, ROOM_UTILIZATION, ENROLLMENT

    @NotBlank(message = "Target ID is required")
    private String targetId;

    private String modelId;
    private int horizonDays;
    private Map<String, Object> parameters;
}
