package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;

import java.util.List;

public interface FacultyLeaveService {

    LeaveResponseDto submitLeaveRequest(String tenantId, String userId, LeaveRequestDto request);

    LeaveResponseDto approveLeaveRequest(String leaveRequestId, String approverUserId);

    LeaveResponseDto rejectLeaveRequest(String leaveRequestId, String approverUserId);

    List<LeaveResponseDto> getLeavesByFaculty(String facultyId);

    List<LeaveResponseDto> getPendingLeaves(String tenantId);
}
