package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceCorrectionRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;

import java.util.List;

public interface AttendanceCorrectionService {

    AttendanceResponse submitCorrectionRequest(String tenantId, String userId, AttendanceCorrectionRequest request);

    AttendanceResponse approveCorrectionByFaculty(String tenantId, String facultyUserId, String correctionId, String comments);

    AttendanceResponse approveCorrectionByHOD(String tenantId, String hodUserId, String correctionId, String comments);

    AttendanceResponse rejectCorrection(String tenantId, String userId, String correctionId, String comments);

    List<AttendanceResponse> getPendingCorrections(String tenantId, CorrectionStatus status);
}
