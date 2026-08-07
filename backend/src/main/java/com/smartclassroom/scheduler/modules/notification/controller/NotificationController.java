package com.smartclassroom.scheduler.modules.notification.controller;

import com.smartclassroom.scheduler.modules.notification.dto.*;
import com.smartclassroom.scheduler.modules.notification.entity.NotificationPreferenceEntity;
import com.smartclassroom.scheduler.modules.notification.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for notification dispatch, in-app inbox management, status tracking, and preferences.
 */
@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final InAppNotificationService inAppNotificationService;
    private final DeliveryTrackingService deliveryTrackingService;
    private final PreferenceService preferenceService;

    // ===== SEND NOTIFICATION =====

    /**
     * Send notification to one or multiple recipients.
     * POST /api/v1/notifications/send?tenantId=...&senderUserId=...
     */
    @PostMapping("/send")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<List<NotificationResponse>> sendNotification(
            @RequestParam String tenantId,
            @RequestParam String senderUserId,
            @Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(notificationService.sendNotification(tenantId, senderUserId, request));
    }

    /**
     * Retry failed notification delivery.
     * POST /api/v1/notifications/retry/{notificationId}?tenantId=...
     */
    @PostMapping("/retry/{notificationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<NotificationResponse> retryNotification(
            @PathVariable String notificationId,
            @RequestParam String tenantId) {
        return ResponseEntity.ok(notificationService.retryNotification(tenantId, notificationId));
    }

    // ===== IN-APP INBOX =====

    /**
     * Get paginated notifications for current recipient user.
     * GET /api/v1/notifications/inbox/{recipientId}?page=0&size=20
     */
    @GetMapping("/inbox/{recipientId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Page<NotificationResponse>> getInbox(
            @PathVariable String recipientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(inAppNotificationService.getUserNotifications(recipientId, PageRequest.of(page, size)));
    }

    /**
     * Get unread notifications for recipient user.
     * GET /api/v1/notifications/unread/{recipientId}
     */
    @GetMapping("/unread/{recipientId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<List<NotificationResponse>> getUnreadNotifications(@PathVariable String recipientId) {
        return ResponseEntity.ok(inAppNotificationService.getUnreadNotifications(recipientId));
    }

    /**
     * Get unread notification count.
     * GET /api/v1/notifications/unread-count/{recipientId}
     */
    @GetMapping("/unread-count/{recipientId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Long> getUnreadCount(@PathVariable String recipientId) {
        return ResponseEntity.ok(inAppNotificationService.getUnreadCount(recipientId));
    }

    /**
     * Mark single notification as read.
     * POST /api/v1/notifications/read/{notificationId}?recipientId=...
     */
    @PostMapping("/read/{notificationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Void> markAsRead(
            @PathVariable String notificationId,
            @RequestParam String recipientId) {
        inAppNotificationService.markAsRead(notificationId, recipientId);
        return ResponseEntity.ok().build();
    }

    /**
     * Mark all notifications as read for user.
     * POST /api/v1/notifications/read-all/{recipientId}
     */
    @PostMapping("/read-all/{recipientId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Void> markAllAsRead(@PathVariable String recipientId) {
        inAppNotificationService.markAllAsRead(recipientId);
        return ResponseEntity.ok().build();
    }

    /**
     * Delete notification.
     * DELETE /api/v1/notifications/{notificationId}?recipientId=...
     */
    @DeleteMapping("/{notificationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable String notificationId,
            @RequestParam String recipientId) {
        inAppNotificationService.deleteNotification(notificationId, recipientId);
        return ResponseEntity.ok().build();
    }

    // ===== TRACKING & HISTORY =====

    /**
     * Get notification status and retry info.
     * GET /api/v1/notifications/status/{notificationId}
     */
    @GetMapping("/status/{notificationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<DeliveryStatusResponse> getDeliveryStatus(@PathVariable String notificationId) {
        return ResponseEntity.ok(deliveryTrackingService.getDeliveryStatus(notificationId));
    }

    /**
     * Get tenant notification history.
     * GET /api/v1/notifications/history?tenantId=...
     */
    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<NotificationHistoryResponse>> getNotificationHistory(@RequestParam String tenantId) {
        return ResponseEntity.ok(deliveryTrackingService.getNotificationHistory(tenantId));
    }

    // ===== PREFERENCES =====

    /**
     * Get user preferences across channels.
     * GET /api/v1/notifications/preferences/{userId}
     */
    @GetMapping("/preferences/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<List<NotificationPreferenceResponse>> getUserPreferences(@PathVariable String userId) {
        return ResponseEntity.ok(preferenceService.getUserPreferences(userId));
    }

    /**
     * Update user preference for a channel.
     * PUT /api/v1/notifications/preferences/{userId}?tenantId=...
     */
    @PutMapping("/preferences/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<NotificationPreferenceResponse> updatePreference(
            @PathVariable String userId,
            @RequestParam String tenantId,
            @RequestBody NotificationPreferenceEntity preference) {
        return ResponseEntity.ok(preferenceService.updatePreference(tenantId, userId, preference));
    }
}
