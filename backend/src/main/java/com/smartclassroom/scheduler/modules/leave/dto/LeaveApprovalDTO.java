package com.smartclassroom.scheduler.modules.leave.dto;

import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveApprovalDTO {

    private String leaveRequestId;
    private LeaveStatus status;
    private String comments;
}
