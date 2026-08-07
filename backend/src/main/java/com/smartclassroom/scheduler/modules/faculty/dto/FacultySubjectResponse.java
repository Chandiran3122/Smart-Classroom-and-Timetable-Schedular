package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TeachingPriority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultySubjectResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private String facultyName;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private TeachingPriority teachingPriority;
    private Boolean isQualified;
    private Boolean minQualificationMet;
    private Integer maxTeachingHoursPerWeek;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
