package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfileResponse {
    private String id;
    private String universityRegistrationNumber;
    private String rollNumber;
    private String admissionNumber;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String bloodGroup;
    private String email;
    private String phoneNumber;
    private String guardianName;
    private String guardianContact;
    private String emergencyContact;
    private String permanentAddress;
    private String communicationAddress;
    private String profilePhotoUrl;
    private String status;
}
