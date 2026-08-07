package com.smartclassroom.scheduler.modules.analytics.service;

import com.smartclassroom.scheduler.modules.analytics.dto.PredictionExplanationResponse;

/**
 * Service interface exporting Explainable AI (XAI) feature importance and decision trace.
 */
public interface ExplanationService {
    PredictionExplanationResponse getExplanation(String predictionId);
}
