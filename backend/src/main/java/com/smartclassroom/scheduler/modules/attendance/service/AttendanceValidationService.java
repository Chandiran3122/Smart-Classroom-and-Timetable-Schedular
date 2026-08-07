package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;

public interface AttendanceValidationService {

    void validateStudentCheckIn(String tenantId, String studentId, AttendanceRequest request);

    void validateFacultyCheckIn(String tenantId, String facultyId, AttendanceRequest request);
}
