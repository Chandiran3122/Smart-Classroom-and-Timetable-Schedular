package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "faculties", uniqueConstraints = {
        @UniqueConstraint(name = "uk_faculties_tenant_emp_code", columnNames = {"tenant_id", "employee_code"}),
        @UniqueConstraint(name = "uk_faculties_tenant_email", columnNames = {"tenant_id", "email"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "employee_code", nullable = false, length = 50)
    private String employeeCode;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "phone_number", length = 30)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "designation", nullable = false, length = 50)
    private Designation designation;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type", nullable = false, length = 50)
    private EmploymentType employmentType;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "institution_name", length = 150)
    private String institutionName;

    @Column(name = "date_of_joining")
    private LocalDate dateOfJoining;

    @Column(name = "experience_years")
    @Builder.Default
    private Integer experienceYears = 0;

    @Column(name = "highest_qualification", length = 100)
    private String highestQualification;

    @Column(name = "specialization", length = 255)
    private String specialization;

    @Column(name = "research_area", length = 255)
    private String researchArea;

    @Column(name = "office_room", length = 50)
    private String officeRoom;

    @Column(name = "office_extension", length = 30)
    private String officeExtension;

    @Column(name = "office_hours_json", columnDefinition = "TEXT")
    private String officeHoursJson;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_status", length = 50)
    @Builder.Default
    private EmploymentStatus employmentStatus = EmploymentStatus.ACTIVE;

    @Column(name = "profile_photo_url", length = 255)
    private String profilePhotoUrl;

    @Column(name = "biography", columnDefinition = "TEXT")
    private String biography;

    public void markDeleted(String userId) {
        this.isDeleted = true;
        this.deletedAt = java.time.LocalDateTime.now();
        this.deletedBy = userId;
    }

    public void restore() {
        this.isDeleted = false;
        this.deletedAt = null;
        this.deletedBy = null;
    }
}
