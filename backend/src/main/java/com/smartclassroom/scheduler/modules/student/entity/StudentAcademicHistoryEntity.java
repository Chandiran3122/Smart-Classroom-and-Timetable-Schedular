package com.smartclassroom.scheduler.modules.student.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "student_academic_histories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAcademicHistoryEntity {

    @Id
    @Column(length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "student_id", nullable = false, length = 36)
    private String studentId;

    @Column(name = "event_type", nullable = false, length = 50)
    private String eventType;

    @Column(name = "from_semester_id", length = 36)
    private String fromSemesterId;

    @Column(name = "to_semester_id", length = 36)
    private String toSemesterId;

    @Column(name = "from_section_id", length = 36)
    private String fromSectionId;

    @Column(name = "to_section_id", length = 36)
    private String toSectionId;

    @Column(name = "event_description", length = 255)
    private String eventDescription;

    @Column(name = "recorded_at", nullable = false)
    @Builder.Default
    private LocalDateTime recordedAt = LocalDateTime.now();

    @Column(name = "recorded_by", length = 36)
    private String recordedBy;

    @PrePersist
    protected void onCreate() {
        if (id == null) id = UUID.randomUUID().toString();
        if (recordedAt == null) recordedAt = LocalDateTime.now();
    }
}
