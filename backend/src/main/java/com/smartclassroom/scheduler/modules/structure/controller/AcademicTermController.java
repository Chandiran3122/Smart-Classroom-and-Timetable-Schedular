package com.smartclassroom.scheduler.modules.structure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.service.AcademicTermService;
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
@RequestMapping("/api/v1/academic-terms")
@Tag(name = "Academic Term Management", description = "Endpoints for managing university academic terms (Odd, Even, Summer)")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class AcademicTermController {

    private final AcademicTermService academicTermService;

    public AcademicTermController(AcademicTermService academicTermService) {
        this.academicTermService = academicTermService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Create a new academic term")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> createAcademicTerm(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody AcademicTermCreateRequest request) {
        AcademicTermResponse response = academicTermService.createAcademicTerm(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Academic term created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update academic term details")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> updateAcademicTerm(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody AcademicTermUpdateRequest request) {
        AcademicTermResponse response = academicTermService.updateAcademicTerm(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic term updated successfully", null));
    }

    @PostMapping("/{id}/set-current")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Set academic term as current active term")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> setCurrentAcademicTerm(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        AcademicTermResponse response = academicTermService.setCurrentAcademicTerm(userDetails.getTenantId(), id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Academic term set as current active term", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete an academic term")
    public ResponseEntity<ApiResponse<Void>> softDeleteAcademicTerm(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        academicTermService.softDeleteAcademicTerm(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Academic term soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted academic term")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> restoreAcademicTerm(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        AcademicTermResponse response = academicTermService.restoreAcademicTerm(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Academic term restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get academic term details by ID")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> getAcademicTermById(@PathVariable String id) {
        AcademicTermResponse response = academicTermService.getAcademicTermById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic term retrieved successfully", null));
    }

    @GetMapping("/current")
    @Operation(summary = "Get current active academic term")
    public ResponseEntity<ApiResponse<AcademicTermResponse>> getCurrentAcademicTerm(@AuthenticationPrincipal CustomUserDetails userDetails) {
        AcademicTermResponse response = academicTermService.getCurrentAcademicTerm(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Current academic term retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all academic terms in institution")
    public ResponseEntity<ApiResponse<List<AcademicTermResponse>>> getAllAcademicTerms(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<AcademicTermResponse> response = academicTermService.getAllAcademicTerms(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Academic terms retrieved successfully", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter academic terms with pagination")
    public ResponseEntity<ApiResponse<Page<AcademicTermResponse>>> searchAcademicTerms(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody AcademicTermSearchRequest request) {
        Page<AcademicTermResponse> response = academicTermService.searchAcademicTerms(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic term search results retrieved", null));
    }
}
