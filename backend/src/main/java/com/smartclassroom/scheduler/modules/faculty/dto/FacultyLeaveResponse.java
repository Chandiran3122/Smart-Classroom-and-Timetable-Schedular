package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyLeaveResponse {
    private String id;
    private String applicantId;
    private String applicantName;
    private String applicantType; // FACULTY, STUDENT
    private String leaveType;
    private String leaveStatus;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String comments;
    private String substituteFacultyName;
    private LocalDateTime createdAt;
}
