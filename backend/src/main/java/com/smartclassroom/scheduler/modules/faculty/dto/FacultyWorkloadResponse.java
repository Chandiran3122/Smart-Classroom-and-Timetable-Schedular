package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyWorkloadResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private String facultyName;
    private String academicTermId;
    private Integer maxWeeklyHours;
    private Integer minWeeklyHours;
    private Integer lectureHours;
    private Integer labHours;
    private Integer tutorialHours;
    private Integer adminHours;
    private Integer researchHours;
    private Integer mentoringHours;
    private Integer currentAssignedHours;
    private Integer remainingCapacity;
    private Boolean isOverloaded;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
