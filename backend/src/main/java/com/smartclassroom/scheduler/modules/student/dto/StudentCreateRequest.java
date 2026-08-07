package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentCreateRequest {

    @NotBlank(message = "University registration number is mandatory")
    private String universityRegistrationNumber;

    @NotBlank(message = "Roll number is mandatory")
    private String rollNumber;

    @NotBlank(message = "Admission number is mandatory")
    private String admissionNumber;

    @NotBlank(message = "Full name is mandatory")
    private String fullName;

    private String gender;

    private LocalDate dateOfBirth;

    private String bloodGroup;

    private String nationality;

    private String category;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email format is invalid")
    private String email;

    private String phoneNumber;

    private String guardianName;

    private String guardianContact;

    private String emergencyContact;

    private String permanentAddress;

    private String communicationAddress;

    @NotNull(message = "Admission date is mandatory")
    private LocalDate admissionDate;

    private String currentAcademicYearId;

    @NotBlank(message = "Department ID is mandatory")
    private String departmentId;

    @NotBlank(message = "Program ID is mandatory")
    private String programId;

    private String semesterId;

    private String sectionId;

    private String batchId;

    private String mentorFacultyId;

    private StudentStatus currentStatus;

    private String profilePhotoUrl;
}
