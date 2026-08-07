package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_subject_mappings", uniqueConstraints = {
        @UniqueConstraint(name = "uk_faculty_subject", columnNames = {"faculty_id", "subject_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultySubjectEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false, length = 36)
    private String facultyId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Enumerated(EnumType.STRING)
    @Column(name = "teaching_priority", nullable = false, length = 50)
    @Builder.Default
    private TeachingPriority teachingPriority = TeachingPriority.PRIMARY;

    @Column(name = "is_qualified", nullable = false)
    @Builder.Default
    private Boolean isQualified = true;

    @Column(name = "min_qualification_met", nullable = false)
    @Builder.Default
    private Boolean minQualificationMet = true;

    @Column(name = "max_teaching_hours_per_week")
    @Builder.Default
    private Integer maxTeachingHoursPerWeek = 16;
}
