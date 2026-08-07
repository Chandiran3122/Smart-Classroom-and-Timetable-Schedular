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
public class AnnouncementResponse {
    private String id;
    private String title;
    private String content;
    private String announcementType;
    private String facultyId;
    private String facultyName;
    private boolean isPinned;
    private boolean isRead;
    private LocalDateTime createdAt;
}
