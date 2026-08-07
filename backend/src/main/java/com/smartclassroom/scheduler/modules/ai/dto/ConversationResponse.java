package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for conversation session metadata.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConversationResponse {
    private String id;
    private String userId;
    private String roleScope;
    private String title;
    private String providerName;
    private int totalPromptTokens;
    private int totalCompletionTokens;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
