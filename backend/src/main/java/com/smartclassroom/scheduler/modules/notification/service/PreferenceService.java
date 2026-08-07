package com.smartclassroom.scheduler.modules.notification.service;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationPreferenceResponse;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationPreferenceEntity;

import java.util.List;

/**
 * Service interface for managing user notification preferences.
 */
public interface PreferenceService {
    List<NotificationPreferenceResponse> getUserPreferences(String userId);
    NotificationPreferenceResponse updatePreference(String tenantId, String userId, NotificationPreferenceEntity preference);
    boolean isChannelEnabledForUser(String userId, String channel);
    boolean isInQuietHours(String userId, String channel);
}
