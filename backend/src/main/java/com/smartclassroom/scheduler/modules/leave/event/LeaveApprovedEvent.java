package com.smartclassroom.scheduler.modules.leave.event;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import lombok.Getter;

@Getter
public class LeaveApprovedEvent {
    private final String leaveRequestId;
    private final LeaveResponseDto response;

    public LeaveApprovedEvent(String leaveRequestId, LeaveResponseDto response) {
        this.leaveRequestId = leaveRequestId;
        this.response = response;
    }
}
