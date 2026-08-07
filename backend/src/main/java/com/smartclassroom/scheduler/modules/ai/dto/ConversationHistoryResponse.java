package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO for conversation history with message list.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConversationHistoryResponse {
    private String conversationId;
    private String title;
    private String roleScope;
    private List<MessageDto> messages;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MessageDto {
        private String id;
        private String senderType; // USER, ASSISTANT, SYSTEM, TOOL
        private String content;
        private int promptTokens;
        private int completionTokens;
        private long latencyMs;
        private LocalDateTime createdAt;
    }
}
