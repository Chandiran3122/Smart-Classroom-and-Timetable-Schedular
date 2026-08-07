package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.service.FacultyPortalService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/faculty-portal")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
public class FacultyPortalController {

    private final FacultyPortalService portalService;

    public FacultyPortalController(FacultyPortalService portalService) {
        this.portalService = portalService;
    }

    private CustomUserDetails getPrincipal() {
        return (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @GetMapping("/dashboard")
    public ResponseEntity<FacultyDashboardResponse> getDashboard() {
        CustomUserDetails user = getPrincipal();
        FacultyDashboardResponse response = portalService.getDashboard(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/timetable")
    public ResponseEntity<List<FacultyTimetableResponse>> getTimetable(
            @RequestParam(defaultValue = "WEEKLY") String viewType) {
        CustomUserDetails user = getPrincipal();
        List<FacultyTimetableResponse> response = portalService.getTimetable(user.getTenantId(), user.getId(), viewType);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/attendance")
    public ResponseEntity<Void> markAttendance(
            @RequestParam String timetableEntryId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestBody Map<String, AttendanceStatus> studentStatusMap) {
        CustomUserDetails user = getPrincipal();
        portalService.markAttendance(user.getTenantId(), user.getId(), timetableEntryId, date, studentStatusMap);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/attendance/bulk")
    public ResponseEntity<Void> bulkAttendance(
            @RequestParam String timetableEntryId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam List<String> studentIds,
            @RequestParam AttendanceStatus status) {
        CustomUserDetails user = getPrincipal();
        portalService.bulkAttendance(user.getTenantId(), user.getId(), timetableEntryId, date, studentIds, status);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/attendance/corrections")
    public ResponseEntity<List<AttendanceResponse>> getCorrections() {
        CustomUserDetails user = getPrincipal();
        List<AttendanceResponse> response = portalService.getAttendanceCorrections(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/attendance/corrections/{id}/approve")
    public ResponseEntity<Void> approveCorrection(
            @PathVariable String id,
            @RequestParam boolean approve) {
        CustomUserDetails user = getPrincipal();
        portalService.approveCorrection(user.getTenantId(), user.getId(), id, approve);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/students")
    public ResponseEntity<Page<StudentListResponse>> getStudents(
            @RequestParam(required = false) String sectionId,
            @RequestParam(required = false) String batchId,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        CustomUserDetails user = getPrincipal();
        Page<StudentListResponse> response = portalService.getAssignedStudents(
                user.getTenantId(), user.getId(), sectionId, batchId, query, PageRequest.of(page, size)
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/leaves")
    public ResponseEntity<LeaveResponseDto> applyLeave(
            @Valid @RequestBody LeaveRequestDto request) {
        CustomUserDetails user = getPrincipal();
        LeaveResponseDto response = portalService.applyLeave(user.getTenantId(), user.getId(), request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<LeaveResponseDto>> getLeaveHistory() {
        CustomUserDetails user = getPrincipal();
        List<LeaveResponseDto> response = portalService.getLeaveHistory(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/leaves/student-pending")
    public ResponseEntity<List<FacultyLeaveResponse>> getPendingStudentLeaves() {
        CustomUserDetails user = getPrincipal();
        List<FacultyLeaveResponse> response = portalService.getPendingStudentLeaves(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/leaves/student/{id}/approve")
    public ResponseEntity<Void> approveStudentLeave(
            @PathVariable String id,
            @RequestParam boolean approve) {
        CustomUserDetails user = getPrincipal();
        portalService.approveStudentLeave(user.getTenantId(), user.getId(), id, approve);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/workload")
    public ResponseEntity<WorkloadResponse> getWorkload() {
        CustomUserDetails user = getPrincipal();
        WorkloadResponse response = portalService.getWorkload(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resources")
    public ResponseEntity<AcademicResourceResponse> uploadResource(
            @RequestParam String subjectId,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String resourceType,
            @RequestParam String fileUrl,
            @RequestParam String fileName,
            @RequestParam long fileSizeBytes) {
        CustomUserDetails user = getPrincipal();
        AcademicResourceResponse response = portalService.uploadResource(
                user.getTenantId(), user.getId(), subjectId, title, description, resourceType, fileUrl, fileName, fileSizeBytes
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/resources")
    public ResponseEntity<List<AcademicResourceResponse>> getResources() {
        CustomUserDetails user = getPrincipal();
        List<AcademicResourceResponse> response = portalService.getUploadedResources(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/announcements")
    public ResponseEntity<List<AnnouncementResponse>> getAnnouncements() {
        CustomUserDetails user = getPrincipal();
        List<AnnouncementResponse> response = portalService.getAnnouncements(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/classes/{id}/notes")
    public ResponseEntity<ClassManagementResponse> recordClassNote(
            @PathVariable String id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestBody String content) {
        CustomUserDetails user = getPrincipal();
        ClassManagementResponse response = portalService.recordClassNote(user.getTenantId(), user.getId(), id, date, content);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam String query) {
        CustomUserDetails user = getPrincipal();
        Map<String, Object> response = portalService.universalSearch(user.getTenantId(), user.getId(), query);
        return ResponseEntity.ok(response);
    }
}
