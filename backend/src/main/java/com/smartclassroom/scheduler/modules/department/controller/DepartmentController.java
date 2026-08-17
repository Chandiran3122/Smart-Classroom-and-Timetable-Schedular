package com.smartclassroom.scheduler.modules.department.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.department.dto.*;
import com.smartclassroom.scheduler.modules.department.service.DepartmentService;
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
@RequestMapping("/api/v1/departments")
@Tag(name = "Department Management", description = "Enterprise APIs for managing academic and administrative departments")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Create a new department")
    public ResponseEntity<ApiResponse<DepartmentResponse>> createDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody DepartmentCreateRequest request) {
        DepartmentResponse response = departmentService.createDepartment(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Department created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update department details")
    public ResponseEntity<ApiResponse<DepartmentResponse>> updateDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @Valid @RequestBody DepartmentUpdateRequest request) {
        DepartmentResponse response = departmentService.updateDepartment(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Department updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a department")
    public ResponseEntity<ApiResponse<Void>> softDeleteDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        departmentService.softDeleteDepartment(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Department soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted department")
    public ResponseEntity<ApiResponse<DepartmentResponse>> restoreDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        DepartmentResponse response = departmentService.restoreDepartment(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Department restored successfully", null));
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Activate a department")
    public ResponseEntity<ApiResponse<DepartmentResponse>> activateDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        DepartmentResponse response = departmentService.activateDepartment(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Department activated successfully", null));
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Deactivate a department")
    public ResponseEntity<ApiResponse<DepartmentResponse>> deactivateDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        DepartmentResponse response = departmentService.deactivateDepartment(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Department deactivated successfully", null));
    }

    @PostMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Archive a department")
    public ResponseEntity<ApiResponse<DepartmentResponse>> archiveDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        DepartmentResponse response = departmentService.archiveDepartment(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Department archived successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get department details by ID")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getDepartmentById(@PathVariable String id) {
        DepartmentResponse response = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Department retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get department details by unique code")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getDepartmentByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        DepartmentResponse response = departmentService.getDepartmentByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Department retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active departments in tenant")
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> getAllDepartments(@AuthenticationPrincipal CustomUserDetails userDetails) {
        String tenantId = (userDetails != null && userDetails.getTenantId() != null) ? userDetails.getTenantId() : "default-tenant";
        List<DepartmentResponse> response = departmentService.getAllDepartments(tenantId);
        if (response == null) {
            response = List.of();
        }
        return ResponseEntity.ok(ApiResponse.success(response, "Departments retrieved successfully", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter departments with pagination")
    public ResponseEntity<ApiResponse<Page<DepartmentResponse>>> searchDepartments(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody DepartmentSearchRequest request) {
        Page<DepartmentResponse> response = departmentService.searchDepartments(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Department search results retrieved", null));
    }
}
