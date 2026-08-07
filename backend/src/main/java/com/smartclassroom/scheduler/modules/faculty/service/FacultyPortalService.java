package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.faculty.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface FacultyPortalService {

    FacultyDashboardResponse getDashboard(String tenantId, String facultyId);

    List<FacultyTimetableResponse> getTimetable(String tenantId, String facultyId, String viewType);

    void markAttendance(String tenantId, String facultyId, String timetableEntryId, LocalDate date, Map<String, AttendanceStatus> studentStatusMap);

    void bulkAttendance(String tenantId, String facultyId, String timetableEntryId, LocalDate date, List<String> studentIds, AttendanceStatus status);

    List<AttendanceResponse> getAttendanceCorrections(String tenantId, String facultyId);

    void approveCorrection(String tenantId, String facultyId, String correctionId, boolean approve);

    Page<StudentListResponse> getAssignedStudents(String tenantId, String facultyId, String sectionId, String batchId, String query, Pageable pageable);

    LeaveResponseDto applyLeave(String tenantId, String facultyId, LeaveRequestDto request);

    List<LeaveResponseDto> getLeaveHistory(String tenantId, String facultyId);

    List<FacultyLeaveResponse> getPendingStudentLeaves(String tenantId, String facultyId);

    void approveStudentLeave(String tenantId, String facultyId, String leaveId, boolean approve);

    WorkloadResponse getWorkload(String tenantId, String facultyId);

    AcademicResourceResponse uploadResource(String tenantId, String facultyId, String subjectId, String title, String description, String resourceType, String fileUrl, String fileName, long fileSizeBytes);

    List<AcademicResourceResponse> getUploadedResources(String tenantId, String facultyId);

    List<AnnouncementResponse> getAnnouncements(String tenantId, String facultyId);

    ClassManagementResponse recordClassNote(String tenantId, String facultyId, String timetableEntryId, LocalDate date, String content);

    Map<String, Object> universalSearch(String tenantId, String facultyId, String query);
}
