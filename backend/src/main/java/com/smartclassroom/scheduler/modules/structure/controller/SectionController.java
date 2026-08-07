package com.smartclassroom.scheduler.modules.structure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.service.SectionService;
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
@RequestMapping("/api/v1/sections")
@Tag(name = "Section Management", description = "Endpoints for managing student sections and class capacity bounds")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new section")
    public ResponseEntity<ApiResponse<SectionResponse>> createSection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SectionCreateRequest request) {
        SectionResponse response = sectionService.createSection(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Section created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update section details and capacity")
    public ResponseEntity<ApiResponse<SectionResponse>> updateSection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody SectionUpdateRequest request) {
        SectionResponse response = sectionService.updateSection(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Section updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a section")
    public ResponseEntity<ApiResponse<Void>> softDeleteSection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        sectionService.softDeleteSection(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Section soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted section")
    public ResponseEntity<ApiResponse<SectionResponse>> restoreSection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SectionResponse response = sectionService.restoreSection(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Section restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get section details by ID")
    public ResponseEntity<ApiResponse<SectionResponse>> getSectionById(@PathVariable String id) {
        SectionResponse response = sectionService.getSectionById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Section retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get section details by code")
    public ResponseEntity<ApiResponse<SectionResponse>> getSectionByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        SectionResponse response = sectionService.getSectionByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Section retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active sections in institution")
    public ResponseEntity<ApiResponse<List<SectionResponse>>> getAllSections(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<SectionResponse> response = sectionService.getAllSections(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Sections retrieved successfully", null));
    }

    @GetMapping("/semester/{semesterId}")
    @Operation(summary = "Get all sections by semester ID")
    public ResponseEntity<ApiResponse<List<SectionResponse>>> getSectionsBySemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String semesterId) {
        List<SectionResponse> response = sectionService.getSectionsBySemester(userDetails.getTenantId(), semesterId);
        return ResponseEntity.ok(ApiResponse.success(response, "Sections by semester retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter sections with pagination")
    public ResponseEntity<ApiResponse<Page<SectionResponse>>> searchSections(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody SectionSearchRequest request) {
        Page<SectionResponse> response = sectionService.searchSections(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Section search results retrieved", null));
    }
}
