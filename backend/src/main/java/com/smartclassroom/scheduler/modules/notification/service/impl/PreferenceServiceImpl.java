package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationPreferenceResponse;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationPreferenceEntity;
import com.smartclassroom.scheduler.modules.notification.repository.NotificationPreferenceRepository;
import com.smartclassroom.scheduler.modules.notification.service.PreferenceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for user notification preference management and quiet hours check.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PreferenceServiceImpl implements PreferenceService {

    private final NotificationPreferenceRepository preferenceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<NotificationPreferenceResponse> getUserPreferences(String userId) {
        return preferenceRepository.findByUserIdAndIsDeletedFalse(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public NotificationPreferenceResponse updatePreference(String tenantId, String userId, NotificationPreferenceEntity updated) {
        Optional<NotificationPreferenceEntity> existing = preferenceRepository.findByUserIdAndChannelAndIsDeletedFalse(userId, updated.getChannel());
        NotificationPreferenceEntity entity;
        if (existing.isPresent()) {
            entity = existing.get();
            entity.setEnabled(updated.isEnabled());
            entity.setQuietHoursStart(updated.getQuietHoursStart());
            entity.setQuietHoursEnd(updated.getQuietHoursEnd());
            entity.setLanguageCode(updated.getLanguageCode());
        } else {
            entity = updated;
            entity.setId(UUID.randomUUID().toString());
            entity.setTenantId(tenantId);
            entity.setUserId(userId);
        }
        return toResponse(preferenceRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isChannelEnabledForUser(String userId, String channel) {
        return preferenceRepository.findByUserIdAndChannelAndIsDeletedFalse(userId, channel)
                .map(NotificationPreferenceEntity::isEnabled)
                .orElse(true); // Default to enabled if no explicit preference set
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isInQuietHours(String userId, String channel) {
        Optional<NotificationPreferenceEntity> prefOpt = preferenceRepository.findByUserIdAndChannelAndIsDeletedFalse(userId, channel);
        if (prefOpt.isEmpty()) return false;
        NotificationPreferenceEntity pref = prefOpt.get();
        if (pref.getQuietHoursStart() == null || pref.getQuietHoursEnd() == null) return false;

        LocalTime now = LocalTime.now();
        LocalTime start = pref.getQuietHoursStart();
        LocalTime end = pref.getQuietHoursEnd();

        if (start.isBefore(end)) {
            return !now.isBefore(start) && !now.isAfter(end);
        } else {
            // Quiet hours span midnight
            return !now.isBefore(start) || !now.isAfter(end);
        }
    }

    private NotificationPreferenceResponse toResponse(NotificationPreferenceEntity entity) {
        return NotificationPreferenceResponse.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .channel(entity.getChannel())
                .isEnabled(entity.isEnabled())
                .quietHoursStart(entity.getQuietHoursStart())
                .quietHoursEnd(entity.getQuietHoursEnd())
                .languageCode(entity.getLanguageCode())
                .build();
    }
}
