package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.student.dto.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface StudentPortalService {

    StudentDashboardResponse getDashboard(String tenantId, String studentId);

    List<TimetableResponse> getTimetable(String tenantId, String studentId, String viewType);

    AttendanceSummaryResponse getAttendanceSummary(String tenantId, String studentId);

    List<AnnouncementResponse> getAnnouncements(String tenantId, String studentId);

    void markAnnouncementAsRead(String tenantId, String studentId, String announcementId);

    List<AcademicCalendarResponse> getAcademicCalendar(String tenantId, LocalDate start, LocalDate end);

    StudentProfileResponse getProfile(String tenantId, String studentId);

    StudentProfileResponse updateProfile(String tenantId, String studentId, StudentProfileResponse request);

    AcademicRecordResponse getAcademicRecord(String tenantId, String studentId);

    List<LearningResourceResponse> getLearningResources(String tenantId, String studentId);

    void recordDownload(String tenantId, String studentId, String resourceId);

    Map<String, Object> universalSearch(String tenantId, String studentId, String query);

    // Leave Integration
    LeaveResponseDto applyLeave(String tenantId, String studentId, LeaveRequestDto request);

    LeaveResponseDto cancelLeave(String tenantId, String studentId, String leaveId);

    List<LeaveResponseDto> getLeaveHistory(String tenantId, String studentId);
}
