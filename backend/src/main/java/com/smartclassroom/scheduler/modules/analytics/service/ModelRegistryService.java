package com.smartclassroom.scheduler.modules.analytics.service;

import com.smartclassroom.scheduler.modules.analytics.dto.ModelStatusResponse;
import com.smartclassroom.scheduler.modules.analytics.entity.MLModelRegistryEntity;

/**
 * Service interface for machine learning model registry management.
 */
public interface ModelRegistryService {
    ModelStatusResponse getModelRegistryStatus(String tenantId);
    MLModelRegistryEntity registerModel(String tenantId, String userId, MLModelRegistryEntity model);
    void activateModel(String tenantId, String modelId);
    void rollbackModel(String tenantId, String targetType);
}
