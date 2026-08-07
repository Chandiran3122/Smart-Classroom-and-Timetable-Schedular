package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentType;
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
public class FacultyCreateRequest {

    @NotBlank(message = "Employee code is mandatory")
    private String employeeCode;

    @NotBlank(message = "Full name is mandatory")
    private String fullName;

    private String gender;

    private LocalDate dateOfBirth;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email format is invalid")
    private String email;

    private String phoneNumber;

    @NotNull(message = "Designation is mandatory")
    private Designation designation;

    @NotNull(message = "Employment type is mandatory")
    private EmploymentType employmentType;

    @NotBlank(message = "Department ID is mandatory")
    private String departmentId;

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
}
