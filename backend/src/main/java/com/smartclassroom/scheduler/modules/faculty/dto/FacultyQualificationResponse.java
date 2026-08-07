package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.QualificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyQualificationResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private QualificationType qualificationType;
    private String degreeName;
    private String institutionName;
    private Integer yearOfPassing;
    private String specialization;
    private String gradeOrGpa;
    private String documentUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
