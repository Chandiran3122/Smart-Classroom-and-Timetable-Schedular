package com.smartclassroom.scheduler.modules.attendance.dto;

import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceResponse {

    private String id;
    private String tenantId;
    private String academicYearId;
    private String semesterId;
    private String departmentId;
    private String programId;
    private String sectionId;
    private String batchId;
    private String studentId;
    private String studentName;
    private String facultyId;
    private String facultyName;
    private String subjectId;
    private String subjectCode;
    private String roomId;
    private String roomCode;
    private String timetableEntryId;
    private AttendanceType attendanceType;
    private AttendanceStatus attendanceStatus;
    private String markedBy;
    private LocalDateTime markedTime;
    private AttendanceSource attendanceSource;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
