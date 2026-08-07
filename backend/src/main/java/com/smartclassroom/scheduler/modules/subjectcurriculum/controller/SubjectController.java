package com.smartclassroom.scheduler.modules.subjectcurriculum.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.SubjectService;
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
@RequestMapping("/api/v1/subjects")
@Tag(name = "Subject Management", description = "Endpoints for cataloging academic subjects, weekly hours, and credit bounds")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new subject")
    public ResponseEntity<ApiResponse<SubjectResponse>> createSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SubjectCreateRequest request) {
        SubjectResponse response = subjectService.createSubject(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Subject created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update subject details")
    public ResponseEntity<ApiResponse<SubjectResponse>> updateSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody SubjectUpdateRequest request) {
        SubjectResponse response = subjectService.updateSubject(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a subject")
    public ResponseEntity<ApiResponse<Void>> softDeleteSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        subjectService.softDeleteSubject(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Subject soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted subject")
    public ResponseEntity<ApiResponse<SubjectResponse>> restoreSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SubjectResponse response = subjectService.restoreSubject(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Subject restored successfully", null));
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Activate a subject")
    public ResponseEntity<ApiResponse<SubjectResponse>> activateSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SubjectResponse response = subjectService.activateSubject(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Subject activated successfully", null));
    }

    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Deactivate a subject")
    public ResponseEntity<ApiResponse<SubjectResponse>> deactivateSubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        SubjectResponse response = subjectService.deactivateSubject(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Subject deactivated successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get subject details by ID")
    public ResponseEntity<ApiResponse<SubjectResponse>> getSubjectById(@PathVariable String id) {
        SubjectResponse response = subjectService.getSubjectById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get subject details by code")
    public ResponseEntity<ApiResponse<SubjectResponse>> getSubjectByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        SubjectResponse response = subjectService.getSubjectByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active subjects in institution")
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getAllSubjects(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<SubjectResponse> response = subjectService.getAllSubjects(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Subjects retrieved successfully", null));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get subjects by department ID")
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getSubjectsByDepartment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String departmentId) {
        List<SubjectResponse> response = subjectService.getSubjectsByDepartment(userDetails.getTenantId(), departmentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Subjects by department retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter subjects with pagination")
    public ResponseEntity<ApiResponse<Page<SubjectResponse>>> searchSubjects(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody SubjectSearchRequest request) {
        Page<SubjectResponse> response = subjectService.searchSubjects(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject search results retrieved", null));
    }
}
