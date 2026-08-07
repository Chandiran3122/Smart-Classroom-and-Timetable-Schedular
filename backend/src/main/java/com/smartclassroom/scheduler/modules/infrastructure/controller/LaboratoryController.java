package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryAvailabilityMatrix;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.service.LaboratoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/infrastructure/laboratories")
@Tag(name = "Laboratory Infrastructure Management", description = "Endpoints for specialized academic laboratories, safety levels, and lab supervisors")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class LaboratoryController {

    private final LaboratoryService laboratoryService;

    public LaboratoryController(LaboratoryService laboratoryService) {
        this.laboratoryService = laboratoryService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Register a new academic laboratory")
    public ResponseEntity<ApiResponse<LaboratoryResponse>> createLaboratory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody LaboratoryCreateRequest request) {
        LaboratoryResponse response = laboratoryService.createLaboratory(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Laboratory created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update laboratory details")
    public ResponseEntity<ApiResponse<LaboratoryResponse>> updateLaboratory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody LaboratoryUpdateRequest request) {
        LaboratoryResponse response = laboratoryService.updateLaboratory(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Laboratory details updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a laboratory")
    public ResponseEntity<ApiResponse<Void>> softDeleteLaboratory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        laboratoryService.softDeleteLaboratory(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Laboratory soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted laboratory")
    public ResponseEntity<ApiResponse<LaboratoryResponse>> restoreLaboratory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        LaboratoryResponse response = laboratoryService.restoreLaboratory(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Laboratory restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get laboratory profile by ID")
    public ResponseEntity<ApiResponse<LaboratoryResponse>> getLaboratoryById(@PathVariable String id) {
        LaboratoryResponse response = laboratoryService.getLaboratoryById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Laboratory profile retrieved", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get laboratory profile by code")
    public ResponseEntity<ApiResponse<LaboratoryResponse>> getLaboratoryByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        LaboratoryResponse response = laboratoryService.getLaboratoryByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Laboratory profile retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all active laboratories")
    public ResponseEntity<ApiResponse<List<LaboratoryResponse>>> getAllLaboratories(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<LaboratoryResponse> response = laboratoryService.getAllLaboratories(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All active laboratories retrieved", null));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get laboratories by department ID")
    public ResponseEntity<ApiResponse<List<LaboratoryResponse>>> getLaboratoriesByDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String departmentId) {
        List<LaboratoryResponse> response = laboratoryService.getLaboratoriesByDepartment(userDetails.getTenantId(), departmentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Department laboratories retrieved", null));
    }

    @GetMapping("/{id}/ai-availability-matrix")
    @Operation(summary = "Export reusable AI Laboratory Availability Matrix")
    public ResponseEntity<ApiResponse<LaboratoryAvailabilityMatrix>> getLaboratoryAvailabilityMatrix(@PathVariable String id) {
        LaboratoryAvailabilityMatrix matrix = laboratoryService.getLaboratoryAvailabilityMatrix(id);
        return ResponseEntity.ok(ApiResponse.success(matrix, "Laboratory availability matrix retrieved", null));
    }
}
