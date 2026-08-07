package com.smartclassroom.scheduler.modules.subjectcurriculum.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.ElectiveService;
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
@RequestMapping("/api/v1/electives")
@Tag(name = "Elective Management", description = "Endpoints for managing elective groups, elective pools, and selection bounds")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class ElectiveController {

    private final ElectiveService electiveService;

    public ElectiveController(ElectiveService electiveService) {
        this.electiveService = electiveService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create an elective group")
    public ResponseEntity<ApiResponse<ElectiveGroupResponse>> createElectiveGroup(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody ElectiveGroupRequest request) {
        ElectiveGroupResponse response = electiveService.createElectiveGroup(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Elective group created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update elective group details and subjects")
    public ResponseEntity<ApiResponse<ElectiveGroupResponse>> updateElectiveGroup(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody ElectiveGroupRequest request) {
        ElectiveGroupResponse response = electiveService.updateElectiveGroup(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete an elective group")
    public ResponseEntity<ApiResponse<Void>> softDeleteElectiveGroup(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        electiveService.softDeleteElectiveGroup(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Elective group soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted elective group")
    public ResponseEntity<ApiResponse<ElectiveGroupResponse>> restoreElectiveGroup(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        ElectiveGroupResponse response = electiveService.restoreElectiveGroup(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get elective group details by ID")
    public ResponseEntity<ApiResponse<ElectiveGroupResponse>> getElectiveGroupById(@PathVariable String id) {
        ElectiveGroupResponse response = electiveService.getElectiveGroupById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get elective group details by code")
    public ResponseEntity<ApiResponse<ElectiveGroupResponse>> getElectiveGroupByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        ElectiveGroupResponse response = electiveService.getElectiveGroupByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active elective groups in institution")
    public ResponseEntity<ApiResponse<List<ElectiveGroupResponse>>> getAllElectiveGroups(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<ElectiveGroupResponse> response = electiveService.getAllElectiveGroups(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Elective groups retrieved successfully", null));
    }

    @GetMapping("/curriculum/{curriculumId}")
    @Operation(summary = "Get elective groups by curriculum ID")
    public ResponseEntity<ApiResponse<List<ElectiveGroupResponse>>> getElectiveGroupsByCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String curriculumId) {
        List<ElectiveGroupResponse> response = electiveService.getElectiveGroupsByCurriculum(curriculumId);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective groups by curriculum retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter elective groups with pagination")
    public ResponseEntity<ApiResponse<Page<ElectiveGroupResponse>>> searchElectiveGroups(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody ElectiveGroupSearchRequest request) {
        Page<ElectiveGroupResponse> response = electiveService.searchElectiveGroups(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Elective group search results retrieved", null));
    }
}
