package com.smartclassroom.scheduler.modules.analytics.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity storing AI recommendations generated for students, faculty, and administrators.
 */
@Entity
@Table(name = "recommendation_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class RecommendationHistoryEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "recipient_id", nullable = false, length = 36)
    private String recipientId;

    @Column(name = "recipient_type", nullable = false, length = 30)
    private String recipientType; // STUDENT, FACULTY, ADMIN, DEPT_HEAD

    @Column(name = "category", nullable = false, length = 50)
    private String category; // STUDY_PLAN, ATTENDANCE_RECOVERY, WORKLOAD_BALANCING, ROOM_ALLOCATION, INFRASTRUCTURE

    @Column(name = "title", nullable = false)
    private String title;

    @Lob
    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "priority_score")
    private double priorityScore = 0.0;

    @Column(name = "action_plan_json", columnDefinition = "TEXT")
    private String actionPlanJson;

    @Column(name = "status", length = 20)
    private String status = "PROPOSED"; // PROPOSED, ACCEPTED, REJECTED, COMPLETED
}
