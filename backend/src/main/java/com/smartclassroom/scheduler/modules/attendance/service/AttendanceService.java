package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;

import java.util.List;

public interface AttendanceService {

    AttendanceResponse markStudentAttendance(String tenantId, String studentId, AttendanceRequest request);

    AttendanceResponse markAttendanceManual(String tenantId, String adminOrFacultyUserId, String studentId, AttendanceRequest request);

    List<AttendanceResponse> getStudentAttendanceHistory(String studentId);

    List<AttendanceResponse> getTimetableEntryAttendance(String timetableEntryId);
}
