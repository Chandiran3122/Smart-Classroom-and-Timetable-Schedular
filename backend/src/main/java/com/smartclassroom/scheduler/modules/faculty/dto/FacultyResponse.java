package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyResponse {

    private String id;
    private String tenantId;
    private String employeeCode;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String email;
    private String phoneNumber;
    private Designation designation;
    private EmploymentType employmentType;
    private String departmentId;
    private String departmentName;
    private String institutionName;
    private LocalDate dateOfJoining;
    private Integer experienceYears;
    private String highestQualification;
    private String specialization;
    private String researchArea;
    private String officeRoom;
    private String officeExtension;
    private String officeHoursJson;
    private EmploymentStatus employmentStatus;
    private String profilePhotoUrl;
    private String biography;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
