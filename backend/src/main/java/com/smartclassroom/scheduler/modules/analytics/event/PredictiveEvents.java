package com.smartclassroom.scheduler.modules.analytics.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * Application events published by the Predictive Analytics and Recommendation platform.
 */
public class PredictiveEvents {

    @Getter
    public static class PredictionCompletedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String predictionId;
        private final String targetType;

        public PredictionCompletedEvent(Object source, String tenantId, String predictionId, String targetType) {
            super(source);
            this.tenantId = tenantId;
            this.predictionId = predictionId;
            this.targetType = targetType;
        }
    }

    @Getter
    public static class RecommendationGeneratedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String recipientId;
        private final int count;

        public RecommendationGeneratedEvent(Object source, String tenantId, String recipientId, int count) {
            super(source);
            this.tenantId = tenantId;
            this.recipientId = recipientId;
            this.count = count;
        }
    }

    @Getter
    public static class PredictionFailedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String targetType;
        private final String reason;

        public PredictionFailedEvent(Object source, String tenantId, String targetType, String reason) {
            super(source);
            this.tenantId = tenantId;
            this.targetType = targetType;
            this.reason = reason;
        }
    }

    @Getter
    public static class ModelActivatedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String modelId;

        public ModelActivatedEvent(Object source, String tenantId, String modelId) {
            super(source);
            this.tenantId = tenantId;
            this.modelId = modelId;
        }
    }

    @Getter
    public static class ModelRolledBackEvent extends ApplicationEvent {
        private final String tenantId;
        private final String modelId;

        public ModelRolledBackEvent(Object source, String tenantId, String modelId) {
            super(source);
            this.tenantId = tenantId;
            this.modelId = modelId;
        }
    }
}
