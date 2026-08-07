package com.smartclassroom.scheduler.modules.attendance.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceReportResponse {

    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<AttendanceResponse> records;
    private Map<String, Object> statistics;
}
