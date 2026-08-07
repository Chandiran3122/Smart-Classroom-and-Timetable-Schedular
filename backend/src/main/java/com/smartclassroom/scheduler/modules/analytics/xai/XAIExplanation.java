package com.smartclassroom.scheduler.modules.analytics.xai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Model representing Explainable AI (XAI) feature attribution, confidence bounds, and decision trace.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class XAIExplanation {
    private String modelName;
    private double confidenceScore;
    private Map<String, Double> featureWeights;
    private List<String> decisionTrace;
    private String reasoningSummary;
}
