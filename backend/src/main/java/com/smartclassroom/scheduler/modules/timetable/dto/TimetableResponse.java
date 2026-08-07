package com.smartclassroom.scheduler.modules.timetable.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimetableResponse {

    private String id;
    private String tenantId;
    private String academicYearId;
    private String academicTermId;
    private String departmentId;
    private String programId;
    private String semesterId;
    private String sectionId;
    private String batchId;
    private Integer versionNumber;
    private TimetableStatus status;
    private LocalDateTime generationDate;
    private String generatedBy;
    private Boolean isPublished;
    private Boolean isLocked;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
