package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response DTO containing AI assistant completion, metadata, token usage, and tools invoked.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIResponse {
    private String conversationId;
    private String messageId;
    private String responseMessage;
    private String providerName;
    private int promptTokens;
    private int completionTokens;
    private int totalTokens;
    private long latencyMs;
    private List<String> toolsInvoked;
}
