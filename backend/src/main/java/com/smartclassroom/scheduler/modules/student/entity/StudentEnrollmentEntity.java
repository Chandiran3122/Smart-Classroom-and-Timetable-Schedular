package com.smartclassroom.scheduler.modules.student.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "student_enrollments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class StudentEnrollmentEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "student_id", nullable = false, length = 36)
    private String studentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(name = "section_id", length = 36)
    private String sectionId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "academic_year_id", nullable = false, length = 36)
    private String academicYearId;

    @Column(name = "enrollment_date", nullable = false)
    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "enrollment_status", nullable = false, length = 50)
    @Builder.Default
    private EnrollmentStatus enrollmentStatus = EnrollmentStatus.ENROLLED;

    @Column(name = "registered_credits")
    @Builder.Default
    private Integer registeredCredits = 0;

    @Column(name = "completed_credits")
    @Builder.Default
    private Integer completedCredits = 0;

    @Column(name = "gpa", precision = 4, scale = 2)
    @Builder.Default
    private BigDecimal gpa = BigDecimal.ZERO;

    @Column(name = "remarks", length = 255)
    private String remarks;
}
