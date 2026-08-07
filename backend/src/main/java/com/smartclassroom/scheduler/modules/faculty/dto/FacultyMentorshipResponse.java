package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyMentorshipResponse {

    private String id;
    private String tenantId;
    private String facultyId;
    private String facultyName;
    private String batchId;
    private String sectionId;
    private Integer maxMentees;
    private Integer currentMentees;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
