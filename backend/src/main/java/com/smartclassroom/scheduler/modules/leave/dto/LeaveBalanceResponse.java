package com.smartclassroom.scheduler.modules.leave.dto;

import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveBalanceResponse {

    private String facultyId;
    private LeaveType leaveType;
    private int allocatedDays;
    private int usedDays;
    private int remainingDays;
}
