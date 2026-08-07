package com.smartclassroom.scheduler.modules.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Response DTO containing predictive score, risk level, and XAI feature contributions.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionResponse {
    private String predictionId;
    private String targetType;
    private String targetId;
    private double predictionScore;
    private String riskLevel; // LOW, MEDIUM, HIGH, CRITICAL
    private double confidenceScore;
    private String reasoningSummary;
    private Map<String, Double> featureImportance;
    private LocalDateTime createdAt;
}
