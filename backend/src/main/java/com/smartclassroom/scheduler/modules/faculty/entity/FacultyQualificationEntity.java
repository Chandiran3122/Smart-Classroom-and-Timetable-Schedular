package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_qualifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyQualificationEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false, length = 36)
    private String facultyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "qualification_type", nullable = false, length = 50)
    private QualificationType qualificationType;

    @Column(name = "degree_name", nullable = false, length = 150)
    private String degreeName;

    @Column(name = "institution_name", nullable = false, length = 150)
    private String institutionName;

    @Column(name = "year_of_passing", nullable = false)
    private Integer yearOfPassing;

    @Column(name = "specialization", length = 150)
    private String specialization;

    @Column(name = "grade_or_gpa", length = 20)
    private String gradeOrGpa;

    @Column(name = "document_url", length = 255)
    private String documentUrl;
}
