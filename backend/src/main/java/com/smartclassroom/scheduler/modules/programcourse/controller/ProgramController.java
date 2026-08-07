package com.smartclassroom.scheduler.modules.programcourse.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.programcourse.dto.*;
import com.smartclassroom.scheduler.modules.programcourse.service.ProgramService;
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
@RequestMapping("/api/v1/programs")
@Tag(name = "Program Management", description = "Enterprise APIs for managing degree programs (UG, PG, Doctoral, Diploma)")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Create a new degree program")
    public ResponseEntity<ApiResponse<ProgramResponse>> createProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody ProgramCreateRequest request) {
        ProgramResponse response = programService.createProgram(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Program created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update degree program details")
    public ResponseEntity<ApiResponse<ProgramResponse>> updateProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @Valid @RequestBody ProgramUpdateRequest request) {
        ProgramResponse response = programService.updateProgram(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Program updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a degree program")
    public ResponseEntity<ApiResponse<Void>> softDeleteProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        programService.softDeleteProgram(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Program soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted program")
    public ResponseEntity<ApiResponse<ProgramResponse>> restoreProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        ProgramResponse response = programService.restoreProgram(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Program restored successfully", null));
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Activate a degree program")
    public ResponseEntity<ApiResponse<ProgramResponse>> activateProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        ProgramResponse response = programService.activateProgram(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Program activated successfully", null));
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Deactivate a degree program")
    public ResponseEntity<ApiResponse<ProgramResponse>> deactivateProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        ProgramResponse response = programService.deactivateProgram(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Program deactivated successfully", null));
    }

    @PostMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Archive a degree program")
    public ResponseEntity<ApiResponse<ProgramResponse>> archiveProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        ProgramResponse response = programService.archiveProgram(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Program archived successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get degree program details by ID")
    public ResponseEntity<ApiResponse<ProgramResponse>> getProgramById(@PathVariable String id) {
        ProgramResponse response = programService.getProgramById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Program retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get degree program details by unique code")
    public ResponseEntity<ApiResponse<ProgramResponse>> getProgramByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        ProgramResponse response = programService.getProgramByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Program retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active programs in institution")
    public ResponseEntity<ApiResponse<List<ProgramResponse>>> getAllPrograms(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<ProgramResponse> response = programService.getAllPrograms(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Programs retrieved successfully", null));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get all programs by department ID")
    public ResponseEntity<ApiResponse<List<ProgramResponse>>> getProgramsByDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String departmentId) {
        List<ProgramResponse> response = programService.getProgramsByDepartment(userDetails.getTenantId(), departmentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Programs by department retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter programs with pagination")
    public ResponseEntity<ApiResponse<Page<ProgramResponse>>> searchPrograms(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody ProgramSearchRequest request) {
        Page<ProgramResponse> response = programService.searchPrograms(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Program search results retrieved", null));
    }
}
