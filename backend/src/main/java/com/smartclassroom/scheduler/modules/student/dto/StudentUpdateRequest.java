package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentUpdateRequest {

    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String bloodGroup;
    private String nationality;
    private String category;
    private String phoneNumber;
    private String guardianName;
    private String guardianContact;
    private String emergencyContact;
    private String permanentAddress;
    private String communicationAddress;
    private String departmentId;
    private String programId;
    private String semesterId;
    private String sectionId;
    private String batchId;
    private String mentorFacultyId;
    private StudentStatus currentStatus;
    private String profilePhotoUrl;
}
