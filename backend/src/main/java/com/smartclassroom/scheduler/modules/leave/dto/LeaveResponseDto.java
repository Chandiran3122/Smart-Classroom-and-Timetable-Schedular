package com.smartclassroom.scheduler.modules.leave.dto;

import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveResponseDto {

    private String id;
    private String tenantId;
    private String facultyId;
    private LeaveType leaveType;
    private LeaveStatus leaveStatus;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String approvedBy;
    private LocalDateTime approvedAt;
    private String comments;
    private LocalDateTime createdAt;
}
