package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;

public interface FacultyAttendanceService {

    AttendanceResponse recordFacultyCheckIn(String tenantId, String facultyId, AttendanceRequest request);

    AttendanceResponse recordFacultyCheckOut(String tenantId, String facultyId, AttendanceRequest request);

    AttendanceResponse recordLectureStart(String tenantId, String facultyId, AttendanceRequest request);

    AttendanceResponse recordLectureEnd(String tenantId, String facultyId, AttendanceRequest request);
}
