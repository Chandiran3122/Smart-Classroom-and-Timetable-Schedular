package com.smartclassroom.scheduler.modules.student.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "student_elective_registrations", uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_elective", columnNames = {"student_id", "elective_group_id", "subject_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class StudentElectiveRegistrationEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "student_id", nullable = false, length = 36)
    private String studentId;

    @Column(name = "curriculum_id", nullable = false, length = 36)
    private String curriculumId;

    @Column(name = "elective_group_id", nullable = false, length = 36)
    private String electiveGroupId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Column(name = "preference_priority")
    @Builder.Default
    private Integer preferencePriority = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_status", length = 50)
    @Builder.Default
    private ElectiveRegistrationStatus registrationStatus = ElectiveRegistrationStatus.APPROVED;

    @Column(name = "remarks", length = 255)
    private String remarks;
}
