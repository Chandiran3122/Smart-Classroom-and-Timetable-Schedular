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
public class AnnouncementResponse {
    private String id;
    private String title;
    private String content;
    private String announcementType; // UNIVERSITY, DEPARTMENT, FACULTY, CLASS
    private String targetDepartmentId;
    private String targetDepartmentName;
    private boolean isPinned;
    private boolean isRead;
    private LocalDateTime createdAt;
}
