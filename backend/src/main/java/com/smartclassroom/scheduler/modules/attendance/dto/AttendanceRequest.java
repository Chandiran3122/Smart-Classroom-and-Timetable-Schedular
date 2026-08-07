package com.smartclassroom.scheduler.modules.attendance.dto;

import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceRequest {

    private String studentId;
    
    private String facultyId;

    @NotNull(message = "Timetable entry ID must not be null")
    private String timetableEntryId;

    private LocalDateTime markedTime;

    @NotNull(message = "Attendance source must not be null")
    private AttendanceSource attendanceSource;

    private String deviceFingerprint;

    private String browserFingerprint;

    private Double latitude;

    private Double longitude;

    private String remarks;

    private String qrPayload; // required if attendanceSource is QR
}
