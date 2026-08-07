package com.smartclassroom.scheduler.modules.notification.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

/**
 * Entity representing a single notification record for any channel.
 * Serves as both the in-app inbox entry and the delivery audit record.
 */
@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class NotificationEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "recipient_id", nullable = false, length = 36)
    private String recipientId;

    @Column(name = "recipient_type", nullable = false, length = 30)
    private String recipientType; // STUDENT, FACULTY, ADMIN

    @Column(name = "notification_type", nullable = false, length = 50)
    private String notificationType; // TIMETABLE, ATTENDANCE, LEAVE, ANNOUNCEMENT, REPORT, SYSTEM

    @Column(name = "channel", nullable = false, length = 20)
    private String channel; // EMAIL, SMS, PUSH, IN_APP

    @Column(name = "title", nullable = false)
    private String title;

    @Lob
    @Column(name = "body", nullable = false)
    private String body;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "PENDING"; // PENDING, QUEUED, SENT, DELIVERED, FAILED, DEAD_LETTER

    @Column(name = "is_read")
    private boolean isRead = false;

    @Column(name = "priority", length = 10)
    private String priority = "NORMAL"; // LOW, NORMAL, HIGH, URGENT

    @Column(name = "template_id", length = 36)
    private String templateId;

    @Column(name = "metadata_json", columnDefinition = "TEXT")
    private String metadataJson;

    @Column(name = "scheduled_at")
    private LocalDateTime scheduledAt;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "delivered_at")
    private LocalDateTime deliveredAt;

    @Column(name = "retry_count")
    private int retryCount = 0;

    @Column(name = "max_retries")
    private int maxRetries = 3;

    @Column(name = "failure_reason", length = 500)
    private String failureReason;
}
