package com.smartclassroom.scheduler.modules.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for historical prediction logs.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionHistoryResponse {
    private String id;
    private String targetType;
    private String targetId;
    private double predictionScore;
    private String riskLevel;
    private double confidenceScore;
    private LocalDateTime createdAt;
}
