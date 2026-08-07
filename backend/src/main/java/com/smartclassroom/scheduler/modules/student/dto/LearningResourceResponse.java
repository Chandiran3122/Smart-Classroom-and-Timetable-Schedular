package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LearningResourceResponse {
    private String id;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String title;
    private String description;
    private String resourceType; // COURSE_MATERIAL, LECTURE_NOTES, LAB_MANUAL, ASSIGNMENT, REFERENCE_MATERIAL
    private String fileUrl;
    private String fileName;
    private long fileSizeBytes;
    private String uploadedBy;
    private String instructorName;
    private LocalDateTime createdAt;
}
