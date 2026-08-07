package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyUpdateRequest {

    private String fullName;

    private String gender;

    private LocalDate dateOfBirth;

    private String phoneNumber;

    private Designation designation;

    private EmploymentType employmentType;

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
