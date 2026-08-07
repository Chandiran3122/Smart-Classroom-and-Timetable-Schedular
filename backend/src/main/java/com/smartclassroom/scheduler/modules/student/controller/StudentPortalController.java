package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.student.dto.*;
import com.smartclassroom.scheduler.modules.student.service.StudentPortalService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/student-portal")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'STUDENT')")
public class StudentPortalController {

    private final StudentPortalService portalService;

    public StudentPortalController(StudentPortalService portalService) {
        this.portalService = portalService;
    }

    private CustomUserDetails getPrincipal() {
        return (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @GetMapping("/dashboard")
    public ResponseEntity<StudentDashboardResponse> getDashboard() {
        CustomUserDetails user = getPrincipal();
        StudentDashboardResponse response = portalService.getDashboard(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/timetable")
    public ResponseEntity<List<TimetableResponse>> getTimetable(
            @RequestParam(defaultValue = "WEEKLY") String viewType) {
        CustomUserDetails user = getPrincipal();
        List<TimetableResponse> response = portalService.getTimetable(user.getTenantId(), user.getId(), viewType);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/attendance/summary")
    public ResponseEntity<AttendanceSummaryResponse> getAttendanceSummary() {
        CustomUserDetails user = getPrincipal();
        AttendanceSummaryResponse response = portalService.getAttendanceSummary(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/announcements")
    public ResponseEntity<List<AnnouncementResponse>> getAnnouncements() {
        CustomUserDetails user = getPrincipal();
        List<AnnouncementResponse> response = portalService.getAnnouncements(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/announcements/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable String id) {
        CustomUserDetails user = getPrincipal();
        portalService.markAnnouncementAsRead(user.getTenantId(), user.getId(), id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/calendar")
    public ResponseEntity<List<AcademicCalendarResponse>> getCalendar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        CustomUserDetails user = getPrincipal();
        List<AcademicCalendarResponse> response = portalService.getAcademicCalendar(user.getTenantId(), startDate, endDate);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<StudentProfileResponse> getProfile() {
        CustomUserDetails user = getPrincipal();
        StudentProfileResponse response = portalService.getProfile(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/profile")
    public ResponseEntity<StudentProfileResponse> updateProfile(
            @Valid @RequestBody StudentProfileResponse request) {
        CustomUserDetails user = getPrincipal();
        StudentProfileResponse response = portalService.updateProfile(user.getTenantId(), user.getId(), request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/academic-records")
    public ResponseEntity<AcademicRecordResponse> getAcademicRecords() {
        CustomUserDetails user = getPrincipal();
        AcademicRecordResponse response = portalService.getAcademicRecord(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/resources")
    public ResponseEntity<List<LearningResourceResponse>> getResources() {
        CustomUserDetails user = getPrincipal();
        List<LearningResourceResponse> response = portalService.getLearningResources(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resources/{id}/download")
    public ResponseEntity<Void> recordDownload(@PathVariable String id) {
        CustomUserDetails user = getPrincipal();
        portalService.recordDownload(user.getTenantId(), user.getId(), id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam String query) {
        CustomUserDetails user = getPrincipal();
        Map<String, Object> response = portalService.universalSearch(user.getTenantId(), user.getId(), query);
        return ResponseEntity.ok(response);
    }

    // Leaves Management
    @PostMapping("/leaves")
    public ResponseEntity<LeaveResponseDto> applyLeave(
            @Valid @RequestBody LeaveRequestDto request) {
        CustomUserDetails user = getPrincipal();
        LeaveResponseDto response = portalService.applyLeave(user.getTenantId(), user.getId(), request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/leaves/{id}/cancel")
    public ResponseEntity<LeaveResponseDto> cancelLeave(@PathVariable String id) {
        CustomUserDetails user = getPrincipal();
        LeaveResponseDto response = portalService.cancelLeave(user.getTenantId(), user.getId(), id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<LeaveResponseDto>> getLeaves() {
        CustomUserDetails user = getPrincipal();
        List<LeaveResponseDto> response = portalService.getLeaveHistory(user.getTenantId(), user.getId());
        return ResponseEntity.ok(response);
    }
}
