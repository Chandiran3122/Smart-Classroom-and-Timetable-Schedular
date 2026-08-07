package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for aggregate AI token usage and cost metrics.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenUsageResponse {
    private String tenantId;
    private long totalPromptTokens;
    private long totalCompletionTokens;
    private long totalTokens;
    private double totalEstimatedCostUsd;
}
