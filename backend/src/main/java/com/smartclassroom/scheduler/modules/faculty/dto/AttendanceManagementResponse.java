package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceManagementResponse {
    private String timetableEntryId;
    private String subjectCode;
    private String subjectName;
    private String sectionCode;
    private int totalStudents;
    private int presentCount;
    private int absentCount;
    private double presentPercentage;
    private List<AttendanceResponse> studentAttendanceList;
}
