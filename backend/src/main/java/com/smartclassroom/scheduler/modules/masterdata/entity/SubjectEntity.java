package com.smartclassroom.scheduler.modules.masterdata.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity(name = "MasterdataSubjectEntity")
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "course_id", nullable = false, length = 36)
    private String courseId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Builder.Default
    @Column(name = "subject_type", nullable = false, length = 50)
    private String subjectType = "THEORY"; // THEORY, PRACTICAL, TUTORIAL

    @Builder.Default
    @Column(name = "weekly_lecture_hours", nullable = false)
    private Integer weeklyLectureHours = 3;

    @Builder.Default
    @Column(name = "weekly_lab_hours", nullable = false)
    private Integer weeklyLabHours = 0;

    @Builder.Default
    @Column(name = "required_room_type", nullable = false, length = 50)
    private String requiredRoomType = "LECTURE_HALL";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }
}
