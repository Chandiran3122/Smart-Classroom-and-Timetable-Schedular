package com.smartclassroom.scheduler.modules.analytics.service;

import com.smartclassroom.scheduler.modules.analytics.dto.PredictionRequest;
import com.smartclassroom.scheduler.modules.analytics.dto.PredictionResponse;

/**
 * Service interface for running predictive forecasts.
 */
public interface PredictionService {
    PredictionResponse predict(String tenantId, PredictionRequest request);
}
