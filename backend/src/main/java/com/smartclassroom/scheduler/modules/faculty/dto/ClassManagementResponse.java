package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassManagementResponse {
    private String id;
    private String timetableEntryId;
    private LocalDate classDate;
    private String subjectCode;
    private String subjectName;
    private String sectionCode;
    private String roomCode;
    private String status; // SCHEDULED, COMPLETED, RESCHEDULED, CANCELLED
    private String classNotesContent;
}
