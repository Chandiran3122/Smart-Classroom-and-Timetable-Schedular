package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveApprovalDTO;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;

public interface ApprovalService {

    LeaveResponseDto processApproval(String userId, LeaveApprovalDTO approval);
}
