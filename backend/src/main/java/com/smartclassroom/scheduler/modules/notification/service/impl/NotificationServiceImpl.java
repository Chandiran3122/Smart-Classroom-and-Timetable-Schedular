package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationRequest;
import com.smartclassroom.scheduler.modules.notification.dto.NotificationResponse;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationEntity;
import com.smartclassroom.scheduler.modules.notification.event.NotificationEvents.*;
import com.smartclassroom.scheduler.modules.notification.repository.NotificationRepository;
import com.smartclassroom.scheduler.modules.notification.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Orchestrator service implementation for sending notifications across channels with event publishing.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailService emailService;
    private final SmsService smsService;
    private final PushNotificationService pushNotificationService;
    private final PreferenceService preferenceService;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public List<NotificationResponse> sendNotification(String tenantId, String senderUserId, NotificationRequest request) {
        log.info("Sending notification type={} channel={} recipients={}",
                request.getNotificationType(), request.getChannel(), request.getRecipientIds());

        List<String> recipients = request.getRecipientIds() != null ? request.getRecipientIds() : Collections.emptyList();
        List<NotificationResponse> responses = new ArrayList<>();

        for (String recipientId : recipients) {
            // Check preference & quiet hours
            if (!preferenceService.isChannelEnabledForUser(recipientId, request.getChannel())) {
                log.info("Channel {} disabled for recipient {}", request.getChannel(), recipientId);
                continue;
            }
            if (preferenceService.isInQuietHours(recipientId, request.getChannel())) {
                log.info("Recipient {} is currently in quiet hours for channel {}", recipientId, request.getChannel());
            }

            String id = UUID.randomUUID().toString();
            NotificationEntity entity = NotificationEntity.builder()
                    .id(id)
                    .tenantId(tenantId)
                    .recipientId(recipientId)
                    .recipientType(request.getRecipientType() != null ? request.getRecipientType() : "STUDENT")
                    .notificationType(request.getNotificationType())
                    .channel(request.getChannel())
                    .title(request.getTitle())
                    .body(request.getBody())
                    .status("PENDING")
                    .isRead(false)
                    .priority(request.getPriority() != null ? request.getPriority() : "NORMAL")
                    .templateId(request.getTemplateId())
                    .scheduledAt(request.getScheduledAt())
                    .build();

            entity = notificationRepository.save(entity);
            eventPublisher.publishEvent(new NotificationCreatedEvent(this, tenantId, id, recipientId, request.getChannel()));

            // Dispatch channel
            boolean success = dispatchChannel(request.getChannel(), recipientId, request.getTitle(), request.getBody());
            if (success) {
                entity.setStatus("SENT");
                entity.setSentAt(LocalDateTime.now());
                entity.setDeliveredAt(LocalDateTime.now());
                eventPublisher.publishEvent(new NotificationSentEvent(this, tenantId, id, request.getChannel()));
                eventPublisher.publishEvent(new NotificationDeliveredEvent(this, tenantId, id));
            } else {
                entity.setStatus("FAILED");
                entity.setFailureReason("Dispatch failed on channel " + request.getChannel());
                eventPublisher.publishEvent(new NotificationFailedEvent(this, tenantId, id, entity.getFailureReason()));
            }

            NotificationEntity updated = notificationRepository.save(entity);
            responses.add(toResponse(updated));
        }

        return responses;
    }

    @Override
    @Transactional
    public NotificationResponse retryNotification(String tenantId, String notificationId) {
        return notificationRepository.findById(notificationId)
                .filter(n -> n.getTenantId().equals(tenantId))
                .map(n -> {
                    log.info("Retrying notification {}", notificationId);
                    boolean success = dispatchChannel(n.getChannel(), n.getRecipientId(), n.getTitle(), n.getBody());
                    n.setRetryCount(n.getRetryCount() + 1);
                    if (success) {
                        n.setStatus("SENT");
                        n.setSentAt(LocalDateTime.now());
                        n.setDeliveredAt(LocalDateTime.now());
                        eventPublisher.publishEvent(new NotificationDeliveredEvent(this, tenantId, notificationId));
                    } else {
                        n.setStatus("FAILED");
                        eventPublisher.publishEvent(new NotificationFailedEvent(this, tenantId, notificationId, "Retry failed"));
                    }
                    return toResponse(notificationRepository.save(n));
                })
                .orElseThrow(() -> new RuntimeException("Notification not found: " + notificationId));
    }

    private boolean dispatchChannel(String channel, String recipientId, String title, String body) {
        return switch (channel.toUpperCase()) {
            case "EMAIL" -> emailService.sendEmail(recipientId + "@smartclassroom.edu", title, body);
            case "SMS" -> smsService.sendSms("+15550000000", title + ": " + body);
            case "PUSH" -> pushNotificationService.sendPush("device-token-" + recipientId, title, body, Collections.emptyMap());
            case "IN_APP" -> true; // Saved in DB, available via inbox REST API
            default -> true;
        };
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
