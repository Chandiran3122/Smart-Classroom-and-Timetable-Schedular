package com.smartclassroom.scheduler.modules.attendance.controller;

import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceAnalyticsResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceReportResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.QRCodeResponse;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceAnalyticsService;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceService;
import com.smartclassroom.scheduler.modules.attendance.service.FacultyAttendanceService;
import com.smartclassroom.scheduler.modules.attendance.service.QRCodeService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final FacultyAttendanceService facultyAttendanceService;
    private final QRCodeService qrCodeService;
    private final AttendanceAnalyticsService analyticsService;

    public AttendanceController(AttendanceService attendanceService,
                                FacultyAttendanceService facultyAttendanceService,
                                QRCodeService qrCodeService,
                                AttendanceAnalyticsService analyticsService) {
        this.attendanceService = attendanceService;
        this.facultyAttendanceService = facultyAttendanceService;
        this.qrCodeService = qrCodeService;
        this.analyticsService = analyticsService;
    }

    private CustomUserDetails getPrincipal() {
        return (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @PostMapping("/qr/generate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    public ResponseEntity<QRCodeResponse> generateQRCode(
            @RequestParam String timetableEntryId,
            @RequestParam(defaultValue = "60") int validitySeconds) {
        CustomUserDetails user = getPrincipal();
        QRCodeResponse response = qrCodeService.generateQRCode(user.getTenantId(), timetableEntryId, validitySeconds);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/student/check-in")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'STUDENT')")
    public ResponseEntity<AttendanceResponse> studentCheckIn(
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        String studentId = request.getStudentId() != null ? request.getStudentId() : user.getId();
        AttendanceResponse response = attendanceService.markStudentAttendance(user.getTenantId(), studentId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/manual")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> markManual(
            @RequestParam String studentId,
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        AttendanceResponse response = attendanceService.markAttendanceManual(user.getTenantId(), user.getId(), studentId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/faculty/check-in")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> facultyCheckIn(
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        String facultyId = request.getFacultyId() != null ? request.getFacultyId() : user.getId();
        AttendanceResponse response = facultyAttendanceService.recordFacultyCheckIn(user.getTenantId(), facultyId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/faculty/check-out")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> facultyCheckOut(
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        String facultyId = request.getFacultyId() != null ? request.getFacultyId() : user.getId();
        AttendanceResponse response = facultyAttendanceService.recordFacultyCheckOut(user.getTenantId(), facultyId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/faculty/lecture-start")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> lectureStart(
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        String facultyId = request.getFacultyId() != null ? request.getFacultyId() : user.getId();
        AttendanceResponse response = facultyAttendanceService.recordLectureStart(user.getTenantId(), facultyId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/faculty/lecture-end")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> lectureEnd(
            @Valid @RequestBody AttendanceRequest request) {
        CustomUserDetails user = getPrincipal();
        String facultyId = request.getFacultyId() != null ? request.getFacultyId() : user.getId();
        AttendanceResponse response = facultyAttendanceService.recordLectureEnd(user.getTenantId(), facultyId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/student/{studentId}/history")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY', 'STUDENT')")
    public ResponseEntity<List<AttendanceResponse>> getStudentHistory(@PathVariable String studentId) {
        List<AttendanceResponse> response = attendanceService.getStudentAttendanceHistory(studentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/student/{studentId}/analytics")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY', 'STUDENT')")
    public ResponseEntity<AttendanceAnalyticsResponse> getStudentAnalytics(@PathVariable String studentId) {
        CustomUserDetails user = getPrincipal();
        AttendanceAnalyticsResponse response = analyticsService.getStudentAnalytics(user.getTenantId(), studentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/reports")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    public ResponseEntity<AttendanceReportResponse> generateReport(
            @RequestParam String filterType,
            @RequestParam String filterId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        CustomUserDetails user = getPrincipal();
        AttendanceReportResponse response = analyticsService.generateAttendanceReport(
                user.getTenantId(), filterType, filterId, startDate, endDate
        );
        return ResponseEntity.ok(response);
    }
}
