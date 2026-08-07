package com.smartclassroom.scheduler.modules.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Response DTO providing Explainable AI (XAI) feature importance and decision trace.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionExplanationResponse {
    private String predictionId;
    private String targetType;
    private double confidenceScore;
    private Map<String, Double> featureWeights;
    private List<String> decisionTrace;
    private String reasoningSummary;
}
