package com.smartclassroom.scheduler.service.notification;

import com.smartclassroom.scheduler.modules.notification.dto.*;
import com.smartclassroom.scheduler.modules.notification.entity.*;
import com.smartclassroom.scheduler.modules.notification.repository.*;
import com.smartclassroom.scheduler.modules.notification.service.impl.*;
import com.smartclassroom.scheduler.modules.notification.gateway.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.mail.javamail.JavaMailSender;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for Phase 22: Enterprise Notification & Communication Platform.
 */
@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock private NotificationRepository notificationRepository;
    @Mock private AnnouncementRepository announcementRepository;
    @Mock private NotificationPreferenceRepository preferenceRepository;
    @Mock private NotificationTemplateRepository templateRepository;
    @Mock private JavaMailSender mailSender;
    @Mock private SmsGatewayClient smsGatewayClient;
    @Mock private PushGatewayClient pushGatewayClient;
    @Mock private ApplicationEventPublisher eventPublisher;

    private NotificationServiceImpl notificationService;
    private InAppNotificationServiceImpl inAppNotificationService;
    private AnnouncementServiceImpl announcementService;
    private PreferenceServiceImpl preferenceService;
    private DeliveryTrackingServiceImpl deliveryTrackingService;

    @BeforeEach
    void setUp() {
        EmailServiceImpl emailService = new EmailServiceImpl(mailSender);
        SmsServiceImpl smsService = new SmsServiceImpl(smsGatewayClient);
        PushNotificationServiceImpl pushService = new PushNotificationServiceImpl(pushGatewayClient);
        preferenceService = new PreferenceServiceImpl(preferenceRepository);

        notificationService = new NotificationServiceImpl(
                notificationRepository, emailService, smsService, pushService,
                preferenceService, eventPublisher
        );
        inAppNotificationService = new InAppNotificationServiceImpl(notificationRepository);
        announcementService = new AnnouncementServiceImpl(announcementRepository, eventPublisher);
        deliveryTrackingService = new DeliveryTrackingServiceImpl(notificationRepository);
    }

    // ===== NotificationServiceImpl Tests =====

    @Test
    @DisplayName("Send In-App Notification Successfully")
    void shouldSendInAppNotification() {
        String tenantId = "tenant-1";
        String senderId = "admin-1";

        when(notificationRepository.save(any())).thenAnswer(inv -> {
            NotificationEntity entity = inv.getArgument(0);
            if (entity.getId() == null) entity.setId("notif-1");
            return entity;
        });

        NotificationRequest request = NotificationRequest.builder()
                .notificationType("TIMETABLE")
                .channel("IN_APP")
                .recipientIds(List.of("student-123"))
                .recipientType("STUDENT")
                .title("Timetable Published")
                .body("Your Fall 2026 timetable has been published.")
                .priority("HIGH")
                .build();

        List<NotificationResponse> responses = notificationService.sendNotification(tenantId, senderId, request);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("TIMETABLE", responses.get(0).getNotificationType());
        assertEquals("SENT", responses.get(0).getStatus());
        verify(notificationRepository, atLeastOnce()).save(any(NotificationEntity.class));
    }

    // ===== InAppNotificationServiceImpl Tests =====

    @Test
    @DisplayName("Get User Notifications Inbox Returns Paginated Page")
    void shouldGetUserNotificationsInbox() {
        String recipientId = "student-123";
        NotificationEntity entity = NotificationEntity.builder()
                .recipientId(recipientId)
                .title("Low Attendance Warning")
                .body("Your attendance in CS101 is below 75%.")
                .channel("IN_APP")
                .status("SENT")
                .build();
        entity.setId("n-100");

        when(notificationRepository.findByRecipientIdAndIsDeletedFalseOrderByCreatedAtDesc(eq(recipientId), any(PageRequest.class)))
                .thenReturn(new PageImpl<>(List.of(entity)));

        Page<NotificationResponse> page = inAppNotificationService.getUserNotifications(recipientId, PageRequest.of(0, 10));

        assertNotNull(page);
        assertEquals(1, page.getTotalElements());
        assertEquals("Low Attendance Warning", page.getContent().get(0).getTitle());
    }

    @Test
    @DisplayName("Get Unread Count Returns Correct Number")
    void shouldGetUnreadCount() {
        String recipientId = "student-123";
        when(notificationRepository.countByRecipientIdAndIsReadFalseAndIsDeletedFalse(recipientId)).thenReturn(5L);

        long count = inAppNotificationService.getUnreadCount(recipientId);
        assertEquals(5L, count);
    }

    // ===== AnnouncementServiceImpl Tests =====

    @Test
    @DisplayName("Broadcast Announcement Creates Announcement Record")
    void shouldBroadcastAnnouncement() {
        String tenantId = "tenant-1";
        String publisherId = "admin-1";

        when(announcementRepository.save(any())).thenAnswer(inv -> {
            AnnouncementEntity e = inv.getArgument(0);
            e.setId("anc-1");
            return e;
        });

        AnnouncementRequest request = AnnouncementRequest.builder()
                .title("Campus Holiday Notice")
                .body("The campus will remain closed on Monday.")
                .targetScope("UNIVERSITY")
                .priority("HIGH")
                .isPinned(true)
                .build();

        AnnouncementResponse response = announcementService.broadcastAnnouncement(tenantId, publisherId, request);

        assertNotNull(response);
        assertEquals("Campus Holiday Notice", response.getTitle());
        assertEquals("UNIVERSITY", response.getTargetScope());
        assertTrue(response.isPinned());
    }

    // ===== PreferenceServiceImpl Tests =====

    @Test
    @DisplayName("Check Quiet Hours Correctly")
    void shouldCheckQuietHours() {
        String userId = "user-1";
        NotificationPreferenceEntity pref = NotificationPreferenceEntity.builder()
                .userId(userId)
                .channel("EMAIL")
                .isEnabled(true)
                .quietHoursStart(LocalTime.of(0, 0))
                .quietHoursEnd(LocalTime.of(23, 59))
                .build();

        when(preferenceRepository.findByUserIdAndChannelAndIsDeletedFalse(userId, "EMAIL"))
                .thenReturn(Optional.of(pref));

        boolean inQuietHours = preferenceService.isInQuietHours(userId, "EMAIL");
        assertTrue(inQuietHours);
    }

    // ===== DeliveryTrackingServiceImpl Tests =====

    @Test
    @DisplayName("Get Delivery Status Returns Correct DTO")
    void shouldGetDeliveryStatus() {
        String notifId = "n-1";
        NotificationEntity entity = NotificationEntity.builder()
                .channel("EMAIL")
                .status("SENT")
                .retryCount(0)
                .maxRetries(3)
                .build();
        entity.setId(notifId);

        when(notificationRepository.findById(notifId)).thenReturn(Optional.of(entity));

        DeliveryStatusResponse status = deliveryTrackingService.getDeliveryStatus(notifId);

        assertNotNull(status);
        assertEquals("SENT", status.getStatus());
        assertEquals("EMAIL", status.getChannel());
    }
}
