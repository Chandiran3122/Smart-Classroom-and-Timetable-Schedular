package com.smartclassroom.scheduler.modules.notification.service;

import java.util.Map;

/**
 * Service interface for push notification dispatch.
 */
public interface PushNotificationService {
    boolean sendPush(String deviceToken, String title, String body, Map<String, String> data);
}
