package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveBalanceResponse;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;

import java.util.List;

public interface LeaveService {

    LeaveResponseDto applyLeave(String tenantId, String userId, LeaveRequestDto request);

    List<LeaveBalanceResponse> getLeaveBalances(String facultyId);

    LeaveResponseDto getLeaveDetails(String leaveId);
}
