package com.smartclassroom.scheduler.modules.ai.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * Application events published by the AI Assistant platform.
 */
public class AIEvents {

    @Getter
    public static class ConversationStartedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String conversationId;
        private final String userId;

        public ConversationStartedEvent(Object source, String tenantId, String conversationId, String userId) {
            super(source);
            this.tenantId = tenantId;
            this.conversationId = conversationId;
            this.userId = userId;
        }
    }

    @Getter
    public static class ConversationCompletedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String conversationId;

        public ConversationCompletedEvent(Object source, String tenantId, String conversationId) {
            super(source);
            this.tenantId = tenantId;
            this.conversationId = conversationId;
        }
    }

    @Getter
    public static class PromptProcessedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String conversationId;
        private final String providerName;

        public PromptProcessedEvent(Object source, String tenantId, String conversationId, String providerName) {
            super(source);
            this.tenantId = tenantId;
            this.conversationId = conversationId;
            this.providerName = providerName;
        }
    }

    @Getter
    public static class ToolExecutedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String conversationId;
        private final String toolName;

        public ToolExecutedEvent(Object source, String tenantId, String conversationId, String toolName) {
            super(source);
            this.tenantId = tenantId;
            this.conversationId = conversationId;
            this.toolName = toolName;
        }
    }

    @Getter
    public static class ProviderUnavailableEvent extends ApplicationEvent {
        private final String providerName;

        public ProviderUnavailableEvent(Object source, String providerName) {
            super(source);
            this.providerName = providerName;
        }
    }

    @Getter
    public static class UsageThresholdReachedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String userId;
        private final long totalTokens;

        public UsageThresholdReachedEvent(Object source, String tenantId, String userId, long totalTokens) {
            super(source);
            this.tenantId = tenantId;
            this.userId = userId;
            this.totalTokens = totalTokens;
        }
    }
}
