package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcademicResourceResponse {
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
    private int version;
    private int downloadCount;
    private LocalDateTime createdAt;
}
