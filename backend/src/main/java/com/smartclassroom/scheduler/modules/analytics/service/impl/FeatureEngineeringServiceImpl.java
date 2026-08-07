package com.smartclassroom.scheduler.modules.analytics.service.impl;

import com.smartclassroom.scheduler.modules.analytics.feature.FeatureStore;
import com.smartclassroom.scheduler.modules.analytics.service.FeatureEngineeringService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Service implementation delegating feature extraction to FeatureStore.
 */
@Service
@RequiredArgsConstructor
public class FeatureEngineeringServiceImpl implements FeatureEngineeringService {

    private final FeatureStore featureStore;

    @Override
    public Map<String, Object> extractFeatureVector(String tenantId, String targetType, String targetId) {
        return featureStore.extractFeatures(tenantId, targetType, targetId);
    }
}
