package com.smartclassroom.scheduler.modules.attendance.dto;

import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceCorrectionRequest {

    @NotNull(message = "Attendance ID must not be null")
    private String attendanceId;

    @NotNull(message = "Requested status must not be null")
    private AttendanceStatus requestedStatus;

    @NotNull(message = "Reason must not be null")
    private String reason;

    private String comments;
}
