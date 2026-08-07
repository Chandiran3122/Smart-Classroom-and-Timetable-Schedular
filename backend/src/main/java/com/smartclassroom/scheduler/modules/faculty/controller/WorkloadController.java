package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyWorkloadResponse;
import com.smartclassroom.scheduler.modules.faculty.service.WorkloadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/faculty/workload")
@Tag(name = "Faculty Workload Management", description = "Endpoints for lecture, lab, tutorial, admin, research, and mentoring hours tracking & overload detection")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class WorkloadController {

    private final WorkloadService workloadService;

    public WorkloadController(WorkloadService workloadService) {
        this.workloadService = workloadService;
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get current workload metrics for a faculty member")
    public ResponseEntity<ApiResponse<FacultyWorkloadResponse>> getWorkloadByFaculty(@PathVariable String facultyId) {
        FacultyWorkloadResponse response = workloadService.getWorkloadByFaculty(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty workload retrieved successfully", null));
    }

    @PutMapping("/faculty/{facultyId}/breakdown")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update weekly workload hours breakdown for faculty member")
    public ResponseEntity<ApiResponse<FacultyWorkloadResponse>> updateWeeklyHoursBreakdown(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @RequestParam(required = false) Integer lecture,
            @RequestParam(required = false) Integer lab,
            @RequestParam(required = false) Integer tutorial,
            @RequestParam(required = false) Integer admin,
            @RequestParam(required = false) Integer research,
            @RequestParam(required = false) Integer mentoring) {
        FacultyWorkloadResponse response = workloadService.updateWeeklyHoursBreakdown(facultyId, userDetails.getId(), lecture, lab, tutorial, admin, research, mentoring);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty workload breakdown updated", null));
    }

    @PutMapping("/faculty/{facultyId}/bounds")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Configure min and max weekly teaching workload bounds for faculty member")
    public ResponseEntity<ApiResponse<FacultyWorkloadResponse>> setWorkloadBounds(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @RequestParam(required = false) Integer minWeeklyHours,
            @RequestParam(required = false) Integer maxWeeklyHours) {
        FacultyWorkloadResponse response = workloadService.setWorkloadBounds(facultyId, userDetails.getId(), minWeeklyHours, maxWeeklyHours);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty workload bounds updated", null));
    }

    @GetMapping("/overloaded")
    @Operation(summary = "List all overloaded faculty members exceeding maximum weekly hours")
    public ResponseEntity<ApiResponse<List<FacultyWorkloadResponse>>> getOverloadedFaculty(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<FacultyWorkloadResponse> response = workloadService.getOverloadedFaculty(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Overloaded faculty list retrieved", null));
    }
}
