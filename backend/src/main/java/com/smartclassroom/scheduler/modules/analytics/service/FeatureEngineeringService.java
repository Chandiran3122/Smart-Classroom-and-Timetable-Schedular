package com.smartclassroom.scheduler.modules.analytics.service;

import java.util.Map;

/**
 * Service interface for feature pipeline and feature store extraction.
 */
public interface FeatureEngineeringService {
    Map<String, Object> extractFeatureVector(String tenantId, String targetType, String targetId);
}
