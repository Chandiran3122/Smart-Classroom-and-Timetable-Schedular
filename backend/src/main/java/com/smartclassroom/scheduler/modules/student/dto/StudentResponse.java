package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.AcademicStanding;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {

    private String id;
    private String tenantId;
    private String universityRegistrationNumber;
    private String rollNumber;
    private String admissionNumber;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String bloodGroup;
    private String nationality;
    private String category;
    private String email;
    private String phoneNumber;
    private String guardianName;
    private String guardianContact;
    private String emergencyContact;
    private String permanentAddress;
    private String communicationAddress;
    private LocalDate admissionDate;
    private String currentAcademicYearId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String semesterId;
    private String semesterName;
    private String sectionId;
    private String sectionName;
    private String batchId;
    private String batchName;
    private String mentorFacultyId;
    private String mentorFacultyName;
    private StudentStatus currentStatus;
    private String profilePhotoUrl;
    private BigDecimal cgpa;
    private Integer earnedCredits;
    private AcademicStanding academicStanding;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
