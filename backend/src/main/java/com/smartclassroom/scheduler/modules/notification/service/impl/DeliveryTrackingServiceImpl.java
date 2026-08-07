package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.dto.DeliveryStatusResponse;
import com.smartclassroom.scheduler.modules.notification.dto.NotificationHistoryResponse;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationEntity;
import com.smartclassroom.scheduler.modules.notification.repository.NotificationRepository;
import com.smartclassroom.scheduler.modules.notification.service.DeliveryTrackingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for tracking delivery status and handling retries/dead-lettering.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DeliveryTrackingServiceImpl implements DeliveryTrackingService {

    private final NotificationRepository notificationRepository;

    @Override
    @Transactional(readOnly = true)
    public DeliveryStatusResponse getDeliveryStatus(String notificationId) {
        return notificationRepository.findById(notificationId)
                .map(n -> DeliveryStatusResponse.builder()
                        .notificationId(n.getId())
                        .channel(n.getChannel())
                        .status(n.getStatus())
                        .retryCount(n.getRetryCount())
                        .maxRetries(n.getMaxRetries())
                        .failureReason(n.getFailureReason())
                        .sentAt(n.getSentAt())
                        .deliveredAt(n.getDeliveredAt())
                        .build())
                .orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationHistoryResponse> getNotificationHistory(String tenantId) {
        return notificationRepository.findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId).stream()
                .map(n -> NotificationHistoryResponse.builder()
                        .id(n.getId())
                        .recipientId(n.getRecipientId())
                        .notificationType(n.getNotificationType())
                        .channel(n.getChannel())
                        .title(n.getTitle())
                        .status(n.getStatus())
                        .createdAt(n.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void processFailedRetries(String tenantId) {
        List<NotificationEntity> failedList = notificationRepository
                .findByTenantIdAndStatusAndRetryCountLessThanAndIsDeletedFalse(tenantId, "FAILED", 3);

        for (NotificationEntity n : failedList) {
            n.setRetryCount(n.getRetryCount() + 1);
            if (n.getRetryCount() >= n.getMaxRetries()) {
                n.setStatus("DEAD_LETTER");
                log.warn("Notification {} moved to DEAD_LETTER queue", n.getId());
            } else {
                n.setStatus("PENDING");
                log.info("Notification {} queued for retry #{}", n.getId(), n.getRetryCount());
            }
            notificationRepository.save(n);
        }
    }
}
