package com.smartclassroom.scheduler.modules.attendance.controller;

import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceCorrectionRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceCorrectionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance/corrections")
public class AttendanceCorrectionController {

    private final AttendanceCorrectionService correctionService;

    public AttendanceCorrectionController(AttendanceCorrectionService correctionService) {
        this.correctionService = correctionService;
    }

    private CustomUserDetails getPrincipal() {
        return (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @PostMapping("/request")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'STUDENT')")
    public ResponseEntity<AttendanceResponse> submitRequest(
            @Valid @RequestBody AttendanceCorrectionRequest request) {
        CustomUserDetails user = getPrincipal();
        AttendanceResponse response = correctionService.submitCorrectionRequest(user.getTenantId(), user.getId(), request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/approve-faculty")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> approveFaculty(
            @PathVariable String id,
            @RequestParam(required = false, defaultValue = "") String comments) {
        CustomUserDetails user = getPrincipal();
        AttendanceResponse response = correctionService.approveCorrectionByFaculty(user.getTenantId(), user.getId(), id, comments);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/approve-hod")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    public ResponseEntity<AttendanceResponse> approveHOD(
            @PathVariable String id,
            @RequestParam(required = false, defaultValue = "") String comments) {
        CustomUserDetails user = getPrincipal();
        AttendanceResponse response = correctionService.approveCorrectionByHOD(user.getTenantId(), user.getId(), id, comments);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    public ResponseEntity<AttendanceResponse> reject(
            @PathVariable String id,
            @RequestParam(required = false, defaultValue = "") String comments) {
        CustomUserDetails user = getPrincipal();
        AttendanceResponse response = correctionService.rejectCorrection(user.getTenantId(), user.getId(), id, comments);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    public ResponseEntity<List<AttendanceResponse>> getPending(
            @RequestParam CorrectionStatus status) {
        CustomUserDetails user = getPrincipal();
        List<AttendanceResponse> response = correctionService.getPendingCorrections(user.getTenantId(), status);
        return ResponseEntity.ok(response);
    }
}
