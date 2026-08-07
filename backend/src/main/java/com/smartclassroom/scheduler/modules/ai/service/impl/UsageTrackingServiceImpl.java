package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.dto.TokenUsageResponse;
import com.smartclassroom.scheduler.modules.ai.entity.AITokenUsageEntity;
import com.smartclassroom.scheduler.modules.ai.repository.AITokenUsageRepository;
import com.smartclassroom.scheduler.modules.ai.service.UsageTrackingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Service implementation for tracking AI token consumption and estimated costs.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UsageTrackingServiceImpl implements UsageTrackingService {

    private final AITokenUsageRepository tokenUsageRepository;

    @Override
    @Transactional
    public void recordUsage(String tenantId, String userId, String providerName, int promptTokens, int completionTokens) {
        double cost = (promptTokens * 0.00001) + (completionTokens * 0.00003); // Standard estimated LLM rates
        AITokenUsageEntity entity = AITokenUsageEntity.builder()
                .id(UUID.randomUUID().toString())
                .tenantId(tenantId)
                .userId(userId)
                .providerName(providerName)
                .promptTokens(promptTokens)
                .completionTokens(completionTokens)
                .estimatedCostUsd(cost)
                .build();
        tokenUsageRepository.save(entity);
        log.info("Recorded AI usage for user {}: promptTokens={} completionTokens={} cost=${}",
                userId, promptTokens, completionTokens, String.format("%.4f", cost));
    }

    @Override
    @Transactional(readOnly = true)
    public TokenUsageResponse getTenantTokenUsage(String tenantId) {
        List<AITokenUsageEntity> usages = tokenUsageRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        long promptTotal = usages.stream().mapToLong(AITokenUsageEntity::getPromptTokens).sum();
        long compTotal = usages.stream().mapToLong(AITokenUsageEntity::getCompletionTokens).sum();
        double costTotal = usages.stream().mapToDouble(AITokenUsageEntity::getEstimatedCostUsd).sum();

        return TokenUsageResponse.builder()
                .tenantId(tenantId)
                .totalPromptTokens(promptTotal)
                .totalCompletionTokens(compTotal)
                .totalTokens(promptTotal + compTotal)
                .totalEstimatedCostUsd(costTotal)
                .build();
    }
}
