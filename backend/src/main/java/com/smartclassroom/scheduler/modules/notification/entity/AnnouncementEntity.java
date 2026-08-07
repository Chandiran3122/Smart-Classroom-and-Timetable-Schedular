package com.smartclassroom.scheduler.modules.notification.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

/**
 * Entity representing a broadcast announcement targeting university, department, program, or section.
 */
@Entity(name = "NotificationAnnouncementEntity")
@Table(name = "announcements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AnnouncementEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "title", nullable = false)
    private String title;

    @Lob
    @Column(name = "body", nullable = false)
    private String body;

    @Column(name = "target_scope", nullable = false, length = 30)
    private String targetScope; // UNIVERSITY, DEPARTMENT, PROGRAM, SECTION, FACULTY_ONLY, STUDENT_ONLY

    @Column(name = "scope_id", length = 36)
    private String scopeId; // Optional: dept/program/section id when scoped

    @Column(name = "priority", length = 10)
    private String priority = "NORMAL"; // LOW, NORMAL, HIGH, URGENT

    @Column(name = "is_pinned")
    private boolean isPinned = false;

    @Column(name = "published_by", nullable = false, length = 36)
    private String publishedBy;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;
}
