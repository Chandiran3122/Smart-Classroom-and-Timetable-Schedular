package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentListResponse {
    private String studentId;
    private String rollNumber;
    private String fullName;
    private String sectionCode;
    private String email;
    private double overallAttendancePercentage;
    private double cgpa;
    private String academicStatus;
}
