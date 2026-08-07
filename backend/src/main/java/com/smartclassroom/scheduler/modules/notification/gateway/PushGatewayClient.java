package com.smartclassroom.scheduler.modules.notification.gateway;

import java.util.Map;

/**
 * Gateway client interface for dispatching push notifications.
 * Can be implemented via Firebase Cloud Messaging (FCM) or Apple Push Notification service (APNs).
 */
public interface PushGatewayClient {
    boolean sendPushNotification(String deviceToken, String title, String body, Map<String, String> data);
}
