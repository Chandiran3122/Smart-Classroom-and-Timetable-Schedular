package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.dto.ai.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyDashboardResponse {
    private List<FacultyTimetableResponse> todaySchedule;
    private FacultyTimetableResponse nextClass;
    private WorkloadResponse teachingWorkload;
    private List<FacultyTimetableResponse> pendingAttendance;
    private List<FacultyLeaveResponse> pendingLeaveApprovals;
    private List<AnnouncementResponse> departmentAnnouncements;
    private List<ClassManagementResponse> recentTimetableChanges;
    private List<String> quickActions;
    private List<FacultyTimetableResponse> upcomingClasses;
    
    // AI Prep Fields
    private List<TeachingRecommendation> teachingRecommendations;
    private WorkloadOptimization workloadOptimization;
    private List<SuggestedSubstitute> substituteSuggestions;
    private List<AttendanceRiskAlert> attendanceRiskAlerts;
    private List<ScheduleSuggestion> scheduleSuggestions;
}
