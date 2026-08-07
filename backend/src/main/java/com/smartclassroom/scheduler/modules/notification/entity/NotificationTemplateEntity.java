package com.smartclassroom.scheduler.modules.notification.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for storing reusable notification templates with dynamic placeholders.
 */
@Entity
@Table(name = "notification_templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class NotificationTemplateEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "template_name", nullable = false)
    private String templateName;

    @Column(name = "channel", nullable = false, length = 20)
    private String channel; // EMAIL, SMS, PUSH, IN_APP

    @Column(name = "category", nullable = false, length = 100)
    private String category; // ATTENDANCE, TIMETABLE, LEAVE, ANNOUNCEMENT, REPORT

    @Column(name = "subject", length = 500)
    private String subject; // Used for EMAIL channel

    @Lob
    @Column(name = "body", nullable = false)
    private String body; // Supports {{placeholder}} syntax

    @Column(name = "placeholders_json", columnDefinition = "TEXT")
    private String placeholdersJson; // JSON array of placeholder names

    @Column(name = "template_version")
    private int templateVersion = 1;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_by", length = 36)
    private String createdBy;
}
