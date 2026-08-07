package com.smartclassroom.scheduler.modules.student.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "students", uniqueConstraints = {
        @UniqueConstraint(name = "uk_students_tenant_reg", columnNames = {"tenant_id", "university_registration_number"}),
        @UniqueConstraint(name = "uk_students_tenant_roll", columnNames = {"tenant_id", "roll_number"}),
        @UniqueConstraint(name = "uk_students_tenant_admission", columnNames = {"tenant_id", "admission_number"}),
        @UniqueConstraint(name = "uk_students_tenant_email", columnNames = {"tenant_id", "email"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class StudentEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "university_registration_number", nullable = false, length = 50)
    private String universityRegistrationNumber;

    @Column(name = "roll_number", nullable = false, length = 50)
    private String rollNumber;

    @Column(name = "admission_number", nullable = false, length = 50)
    private String admissionNumber;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "blood_group", length = 10)
    private String bloodGroup;

    @Column(name = "nationality", length = 50)
    @Builder.Default
    private String nationality = "Indian";

    @Column(name = "category", length = 50)
    @Builder.Default
    private String category = "GENERAL";

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "phone_number", length = 30)
    private String phoneNumber;

    @Column(name = "guardian_name", length = 150)
    private String guardianName;

    @Column(name = "guardian_contact", length = 30)
    private String guardianContact;

    @Column(name = "emergency_contact", length = 30)
    private String emergencyContact;

    @Column(name = "permanent_address", columnDefinition = "TEXT")
    private String permanentAddress;

    @Column(name = "communication_address", columnDefinition = "TEXT")
    private String communicationAddress;

    @Column(name = "admission_date", nullable = false)
    private LocalDate admissionDate;

    @Column(name = "current_academic_year_id", length = 36)
    private String currentAcademicYearId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "semester_id", length = 36)
    private String semesterId;

    @Column(name = "section_id", length = 36)
    private String sectionId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "mentor_faculty_id", length = 36)
    private String mentorFacultyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status", length = 50)
    @Builder.Default
    private StudentStatus currentStatus = StudentStatus.ACTIVE;

    @Column(name = "profile_photo_url", length = 255)
    private String profilePhotoUrl;

    @Column(name = "cgpa", precision = 4, scale = 2)
    @Builder.Default
    private BigDecimal cgpa = BigDecimal.ZERO;

    @Column(name = "earned_credits")
    @Builder.Default
    private Integer earnedCredits = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "academic_standing", length = 50)
    @Builder.Default
    private AcademicStanding academicStanding = AcademicStanding.GOOD_STANDING;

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
