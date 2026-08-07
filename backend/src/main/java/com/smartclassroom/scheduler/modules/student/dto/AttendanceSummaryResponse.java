package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceSummaryResponse {
    private double overallPercentage;
    private Map<String, Double> subjectPercentages; // Subject ID -> Percentage
    private Map<String, Double> monthlyPercentages; // Month -> Percentage
    private List<AttendanceResponse> history;
}
