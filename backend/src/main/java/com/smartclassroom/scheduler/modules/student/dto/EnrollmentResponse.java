package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.EnrollmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponse {

    private String id;
    private String tenantId;
    private String studentId;
    private String studentName;
    private String programId;
    private String programName;
    private String semesterId;
    private String semesterName;
    private String sectionId;
    private String sectionName;
    private String batchId;
    private String batchName;
    private String academicYearId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus enrollmentStatus;
    private Integer registeredCredits;
    private Integer completedCredits;
    private BigDecimal gpa;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
