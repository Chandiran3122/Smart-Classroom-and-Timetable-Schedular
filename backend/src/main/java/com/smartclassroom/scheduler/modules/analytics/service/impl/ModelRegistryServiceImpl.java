package com.smartclassroom.scheduler.modules.analytics.service.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.ModelStatusResponse;
import com.smartclassroom.scheduler.modules.analytics.dto.ModelStatusResponse.ModelInfoDto;
import com.smartclassroom.scheduler.modules.analytics.entity.MLModelRegistryEntity;
import com.smartclassroom.scheduler.modules.analytics.event.PredictiveEvents.ModelActivatedEvent;
import com.smartclassroom.scheduler.modules.analytics.event.PredictiveEvents.ModelRolledBackEvent;
import com.smartclassroom.scheduler.modules.analytics.repository.MLModelRegistryRepository;
import com.smartclassroom.scheduler.modules.analytics.service.ModelRegistryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for machine learning model lifecycle and version registry management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ModelRegistryServiceImpl implements ModelRegistryService {

    private final MLModelRegistryRepository modelRegistryRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional(readOnly = true)
    public ModelStatusResponse getModelRegistryStatus(String tenantId) {
        List<ModelInfoDto> models = modelRegistryRepository.findByTenantIdAndIsDeletedFalse(tenantId).stream()
                .map(m -> ModelInfoDto.builder()
                        .modelId(m.getId())
                        .modelName(m.getModelName())
                        .targetType(m.getTargetType())
                        .version(m.getModelVersion())
                        .accuracyScore(m.getAccuracyScore())
                        .f1Score(m.getF1Score())
                        .isActive(m.isActive())
                        .build())
                .collect(Collectors.toList());

        return ModelStatusResponse.builder()
                .activeProvider("HEURISTIC_JAVA_ENGINE")
                .models(models)
                .build();
    }

    @Override
    @Transactional
    public MLModelRegistryEntity registerModel(String tenantId, String userId, MLModelRegistryEntity model) {
        model.setId(UUID.randomUUID().toString());
        model.setTenantId(tenantId);
        model.setCreatedBy(userId);
        model.setActive(true);
        log.info("Registered new ML model {} version={}", model.getModelName(), model.getModelVersion());
        return modelRegistryRepository.save(model);
    }

    @Override
    @Transactional
    public void activateModel(String tenantId, String modelId) {
        modelRegistryRepository.findById(modelId)
                .filter(m -> m.getTenantId().equals(tenantId))
                .ifPresent(m -> {
                    m.setActive(true);
                    modelRegistryRepository.save(m);
                    eventPublisher.publishEvent(new ModelActivatedEvent(this, tenantId, modelId));
                });
    }

    @Override
    @Transactional
    public void rollbackModel(String tenantId, String targetType) {
        modelRegistryRepository.findByTenantIdAndTargetTypeAndIsActiveTrueAndIsDeletedFalse(tenantId, targetType)
                .ifPresent(m -> {
                    m.setActive(false);
                    modelRegistryRepository.save(m);
                    eventPublisher.publishEvent(new ModelRolledBackEvent(this, tenantId, m.getId()));
                });
    }
}
