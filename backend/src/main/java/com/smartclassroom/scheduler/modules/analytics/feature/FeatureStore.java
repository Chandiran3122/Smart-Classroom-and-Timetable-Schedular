package com.smartclassroom.scheduler.modules.analytics.feature;

import java.util.Map;

/**
 * Interface for Feature Store extracting academic and operational features for prediction models.
 */
public interface FeatureStore {
    Map<String, Object> extractFeatures(String tenantId, String targetType, String targetId);
}
