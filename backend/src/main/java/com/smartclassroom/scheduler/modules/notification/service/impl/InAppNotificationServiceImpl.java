package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationResponse;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationEntity;
import com.smartclassroom.scheduler.modules.notification.repository.NotificationRepository;
import com.smartclassroom.scheduler.modules.notification.service.InAppNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for in-app notifications inbox operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class InAppNotificationServiceImpl implements InAppNotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getUserNotifications(String recipientId, Pageable pageable) {
        return notificationRepository.findByRecipientIdAndIsDeletedFalseOrderByCreatedAtDesc(recipientId, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotifications(String recipientId) {
        return notificationRepository.findByRecipientIdAndIsReadFalseAndIsDeletedFalse(recipientId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadCount(String recipientId) {
        return notificationRepository.countByRecipientIdAndIsReadFalseAndIsDeletedFalse(recipientId);
    }

    @Override
    @Transactional
    public void markAsRead(String notificationId, String recipientId) {
        notificationRepository.findById(notificationId)
                .filter(n -> n.getRecipientId().equals(recipientId))
                .ifPresent(n -> {
                    n.setRead(true);
                    notificationRepository.save(n);
                });
    }

    @Override
    @Transactional
    public void markAllAsRead(String recipientId) {
        List<NotificationEntity> unread = notificationRepository.findByRecipientIdAndIsReadFalseAndIsDeletedFalse(recipientId);
        unread.forEach(n -> n.setRead(true));
        notificationRepository.saveAll(unread);
    }

    @Override
    @Transactional
    public void deleteNotification(String notificationId, String recipientId) {
        notificationRepository.findById(notificationId)
                .filter(n -> n.getRecipientId().equals(recipientId))
                .ifPresent(n -> {
                    n.setIsDeleted(true);
                    notificationRepository.save(n);
                });
    }

    private NotificationResponse toResponse(NotificationEntity entity) {
        return NotificationResponse.builder()
                .id(entity.getId())
                .recipientId(entity.getRecipientId())
                .notificationType(entity.getNotificationType())
                .channel(entity.getChannel())
                .title(entity.getTitle())
                .body(entity.getBody())
                .status(entity.getStatus())
                .isRead(entity.isRead())
                .priority(entity.getPriority())
                .scheduledAt(entity.getScheduledAt())
                .sentAt(entity.getSentAt())
                .deliveredAt(entity.getDeliveredAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
