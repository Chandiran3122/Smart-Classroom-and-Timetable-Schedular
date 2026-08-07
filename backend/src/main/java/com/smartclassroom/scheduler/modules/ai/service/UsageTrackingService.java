package com.smartclassroom.scheduler.modules.ai.service;

import com.smartclassroom.scheduler.modules.ai.dto.TokenUsageResponse;

/**
 * Service interface for recording token usage metrics and calculating cost estimates.
 */
public interface UsageTrackingService {
    void recordUsage(String tenantId, String userId, String providerName, int promptTokens, int completionTokens);
    TokenUsageResponse getTenantTokenUsage(String tenantId);
}
