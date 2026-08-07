package com.smartclassroom.scheduler.modules.structure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.service.SemesterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/semesters")
@Tag(name = "Semester Management", description = "Endpoints for managing program semesters, credit bounds, and term tracks")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class SemesterController {

    private final SemesterService semesterService;

    public SemesterController(SemesterService semesterService) {
        this.semesterService = semesterService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new semester")
    public ResponseEntity<ApiResponse<SemesterResponse>> createSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SemesterCreateRequest request) {
        SemesterResponse response = semesterService.createSemester(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Semester created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update semester details")
    public ResponseEntity<ApiResponse<SemesterResponse>> updateSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody SemesterUpdateRequest request) {
        SemesterResponse response = semesterService.updateSemester(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Semester updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a semester")
    public ResponseEntity<ApiResponse<Void>> softDeleteSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        semesterService.softDeleteSemester(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Semester soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted semester")
    public ResponseEntity<ApiResponse<SemesterResponse>> restoreSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SemesterResponse response = semesterService.restoreSemester(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Semester restored successfully", null));
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Activate a semester")
    public ResponseEntity<ApiResponse<SemesterResponse>> activateSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SemesterResponse response = semesterService.activateSemester(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Semester activated successfully", null));
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Deactivate a semester")
    public ResponseEntity<ApiResponse<SemesterResponse>> deactivateSemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SemesterResponse response = semesterService.deactivateSemester(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Semester deactivated successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get semester details by ID")
    public ResponseEntity<ApiResponse<SemesterResponse>> getSemesterById(@PathVariable String id) {
        SemesterResponse response = semesterService.getSemesterById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Semester retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active semesters in institution")
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getAllSemesters(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<SemesterResponse> response = semesterService.getAllSemesters(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Semesters retrieved successfully", null));
    }

    @GetMapping("/program/{programId}")
    @Operation(summary = "Get all semesters by program ID ordered by semester number")
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getSemestersByProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String programId) {
        List<SemesterResponse> response = semesterService.getSemestersByProgram(userDetails.getTenantId(), programId);
        return ResponseEntity.ok(ApiResponse.success(response, "Semesters by program retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter semesters with pagination")
    public ResponseEntity<ApiResponse<Page<SemesterResponse>>> searchSemesters(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody SemesterSearchRequest request) {
        Page<SemesterResponse> response = semesterService.searchSemesters(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Semester search results retrieved", null));
    }
}
