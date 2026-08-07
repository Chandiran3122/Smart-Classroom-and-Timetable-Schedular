package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_workloads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyWorkloadEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false, unique = true, length = 36)
    private String facultyId;

    @Column(name = "academic_term_id", length = 36)
    private String academicTermId;

    @Column(name = "max_weekly_hours")
    @Builder.Default
    private Integer maxWeeklyHours = 20;

    @Column(name = "min_weekly_hours")
    @Builder.Default
    private Integer minWeeklyHours = 10;

    @Column(name = "lecture_hours")
    @Builder.Default
    private Integer lectureHours = 0;

    @Column(name = "lab_hours")
    @Builder.Default
    private Integer labHours = 0;

    @Column(name = "tutorial_hours")
    @Builder.Default
    private Integer tutorialHours = 0;

    @Column(name = "admin_hours")
    @Builder.Default
    private Integer adminHours = 0;

    @Column(name = "research_hours")
    @Builder.Default
    private Integer researchHours = 0;

    @Column(name = "mentoring_hours")
    @Builder.Default
    private Integer mentoringHours = 0;

    @Column(name = "current_assigned_hours")
    @Builder.Default
    private Integer currentAssignedHours = 0;

    @Column(name = "remaining_capacity")
    @Builder.Default
    private Integer remainingCapacity = 20;

    @Column(name = "is_overloaded", nullable = false)
    @Builder.Default
    private Boolean isOverloaded = false;

    public void recalculate() {
        this.currentAssignedHours = (lectureHours != null ? lectureHours : 0) +
                                   (labHours != null ? labHours : 0) +
                                   (tutorialHours != null ? tutorialHours : 0) +
                                   (adminHours != null ? adminHours : 0) +
                                   (researchHours != null ? researchHours : 0) +
                                   (mentoringHours != null ? mentoringHours : 0);

        int max = (maxWeeklyHours != null ? maxWeeklyHours : 20);
        this.remainingCapacity = Math.max(0, max - currentAssignedHours);
        this.isOverloaded = (currentAssignedHours > max);
    }
}
