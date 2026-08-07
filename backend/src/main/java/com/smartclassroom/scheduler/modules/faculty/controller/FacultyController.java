package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.service.FacultyService;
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
@RequestMapping("/api/v1/faculty")
@Tag(name = "Faculty Management", description = "Endpoints for faculty profiles, designations, contact details, and scheduling constraint matrices")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Onboard a new faculty member profile")
    public ResponseEntity<ApiResponse<FacultyResponse>> createFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody FacultyCreateRequest request) {
        FacultyResponse response = facultyService.createFaculty(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Faculty profile created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update faculty profile details")
    public ResponseEntity<ApiResponse<FacultyResponse>> updateFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody FacultyUpdateRequest request) {
        FacultyResponse response = facultyService.updateFaculty(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty profile updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a faculty profile")
    public ResponseEntity<ApiResponse<Void>> softDeleteFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        facultyService.softDeleteFaculty(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Faculty profile soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted faculty profile")
    public ResponseEntity<ApiResponse<FacultyResponse>> restoreFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        FacultyResponse response = facultyService.restoreFaculty(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty profile restored successfully", null));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update faculty employment status")
    public ResponseEntity<ApiResponse<FacultyResponse>> updateStatus(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestParam EmploymentStatus status) {
        FacultyResponse response = facultyService.updateStatus(id, userDetails.getId(), status);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty status updated successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get faculty details by ID")
    public ResponseEntity<ApiResponse<FacultyResponse>> getFacultyById(@PathVariable String id) {
        FacultyResponse response = facultyService.getFacultyById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty profile retrieved successfully", null));
    }

    @GetMapping("/code/{employeeCode}")
    @Operation(summary = "Get faculty details by employee code")
    public ResponseEntity<ApiResponse<FacultyResponse>> getFacultyByEmployeeCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String employeeCode) {
        FacultyResponse response = facultyService.getFacultyByEmployeeCode(userDetails.getTenantId(), employeeCode);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty profile retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active faculty profiles in institution")
    public ResponseEntity<ApiResponse<List<FacultyResponse>>> getAllFaculty(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<FacultyResponse> response = facultyService.getAllFaculty(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty profiles retrieved successfully", null));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get faculty by department ID")
    public ResponseEntity<ApiResponse<List<FacultyResponse>>> getFacultyByDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String departmentId) {
        List<FacultyResponse> response = facultyService.getFacultyByDepartment(userDetails.getTenantId(), departmentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty by department retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter faculty profiles with pagination")
    public ResponseEntity<ApiResponse<Page<FacultyResponse>>> searchFaculty(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody FacultySearchRequest request) {
        Page<FacultyResponse> response = facultyService.searchFaculty(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty search results retrieved", null));
    }

    @GetMapping("/{id}/ai-constraint-model")
    @Operation(summary = "Get reusable AI Scheduling Constraint Model for faculty member")
    public ResponseEntity<ApiResponse<FacultyConstraintModel>> getFacultyConstraintModel(@PathVariable String id) {
        FacultyConstraintModel model = facultyService.getFacultyConstraintModel(id);
        return ResponseEntity.ok(ApiResponse.success(model, "Faculty constraint model retrieved", null));
    }

    @GetMapping("/{id}/ai-eligibility-model")
    @Operation(summary = "Get reusable AI Teaching Eligibility Model for faculty member")
    public ResponseEntity<ApiResponse<TeachingEligibilityModel>> getTeachingEligibilityModel(@PathVariable String id) {
        TeachingEligibilityModel model = facultyService.getTeachingEligibilityModel(id);
        return ResponseEntity.ok(ApiResponse.success(model, "Teaching eligibility model retrieved", null));
    }
}
