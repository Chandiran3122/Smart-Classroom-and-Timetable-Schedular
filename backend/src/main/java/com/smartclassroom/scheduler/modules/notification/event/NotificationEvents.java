package com.smartclassroom.scheduler.modules.notification.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * Application events published by the notification platform.
 */
public class NotificationEvents {

    @Getter
    public static class NotificationCreatedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String notificationId;
        private final String recipientId;
        private final String channel;

        public NotificationCreatedEvent(Object source, String tenantId, String notificationId, String recipientId, String channel) {
            super(source);
            this.tenantId = tenantId;
            this.notificationId = notificationId;
            this.recipientId = recipientId;
            this.channel = channel;
        }
    }

    @Getter
    public static class NotificationQueuedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String notificationId;

        public NotificationQueuedEvent(Object source, String tenantId, String notificationId) {
            super(source);
            this.tenantId = tenantId;
            this.notificationId = notificationId;
        }
    }

    @Getter
    public static class NotificationSentEvent extends ApplicationEvent {
        private final String tenantId;
        private final String notificationId;
        private final String channel;

        public NotificationSentEvent(Object source, String tenantId, String notificationId, String channel) {
            super(source);
            this.tenantId = tenantId;
            this.notificationId = notificationId;
            this.channel = channel;
        }
    }

    @Getter
    public static class NotificationDeliveredEvent extends ApplicationEvent {
        private final String tenantId;
        private final String notificationId;

        public NotificationDeliveredEvent(Object source, String tenantId, String notificationId) {
            super(source);
            this.tenantId = tenantId;
            this.notificationId = notificationId;
        }
    }

    @Getter
    public static class NotificationFailedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String notificationId;
        private final String reason;

        public NotificationFailedEvent(Object source, String tenantId, String notificationId, String reason) {
            super(source);
            this.tenantId = tenantId;
            this.notificationId = notificationId;
            this.reason = reason;
        }
    }

    @Getter
    public static class AnnouncementBroadcastEvent extends ApplicationEvent {
        private final String tenantId;
        private final String announcementId;
        private final String targetScope;

        public AnnouncementBroadcastEvent(Object source, String tenantId, String announcementId, String targetScope) {
            super(source);
            this.tenantId = tenantId;
            this.announcementId = announcementId;
            this.targetScope = targetScope;
        }
    }
}
