package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.student.dto.ai.AttendancePrediction;
import com.smartclassroom.scheduler.modules.student.dto.ai.PerformancePrediction;
import com.smartclassroom.scheduler.modules.student.dto.ai.RiskAlert;
import com.smartclassroom.scheduler.modules.student.dto.ai.ScheduleSuggestion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDashboardResponse {
    private List<TimetableResponse> todayClasses;
    private TimetableResponse nextClass;
    private double overallAttendancePercentage;
    private List<AcademicCalendarResponse> upcomingExams;
    private List<AnnouncementResponse> recentAnnouncements;
    private List<LeaveResponseDto> pendingLeaves;
    private List<RiskAlert> alerts;
    private AttendancePrediction attendancePrediction;
    private PerformancePrediction performancePrediction;
    private ScheduleSuggestion scheduleSuggestion;
}
