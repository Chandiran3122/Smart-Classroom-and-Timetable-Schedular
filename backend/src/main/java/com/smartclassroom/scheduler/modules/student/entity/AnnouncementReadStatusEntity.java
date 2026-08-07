package com.smartclassroom.scheduler.modules.student.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "announcement_read_status", uniqueConstraints = {
        @UniqueConstraint(name = "uk_announcement_student", columnNames = {"tenant_id", "announcement_id", "student_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnouncementReadStatusEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "announcement_id", nullable = false, length = 36)
    private String announcementId;

    @Column(name = "student_id", nullable = false, length = 36)
    private String studentId;

    @Column(name = "read_at", nullable = false)
    @Builder.Default
    private LocalDateTime readAt = LocalDateTime.now();

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
    }
}
