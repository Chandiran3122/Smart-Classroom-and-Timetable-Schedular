package com.smartclassroom.scheduler.modules.subjectcurriculum.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.PrerequisiteService;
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
@RequestMapping("/api/v1/prerequisites")
@Tag(name = "Prerequisite Management", description = "Endpoints for managing subject prerequisites, co-requisites, and DAG cycle validation")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class PrerequisiteController {

    private final PrerequisiteService prerequisiteService;

    public PrerequisiteController(PrerequisiteService prerequisiteService) {
        this.prerequisiteService = prerequisiteService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Add a prerequisite rule to a subject (validated against circular dependency loops)")
    public ResponseEntity<ApiResponse<PrerequisiteResponse>> addPrerequisite(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody PrerequisiteCreateRequest request) {
        PrerequisiteResponse response = prerequisiteService.addPrerequisite(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Prerequisite mapping created successfully", null));
    }

    @DeleteMapping("/{subjectId}/{prerequisiteSubjectId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Remove a prerequisite mapping")
    public ResponseEntity<ApiResponse<Void>> removePrerequisite(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String subjectId,
            @PathVariable String prerequisiteSubjectId) {
        prerequisiteService.removePrerequisite(subjectId, prerequisiteSubjectId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Prerequisite mapping removed successfully", null));
    }

    @GetMapping("/subject/{subjectId}")
    @Operation(summary = "Get all prerequisites required for a subject")
    public ResponseEntity<ApiResponse<List<PrerequisiteResponse>>> getPrerequisitesForSubject(@PathVariable String subjectId) {
        List<PrerequisiteResponse> response = prerequisiteService.getPrerequisitesForSubject(subjectId);
        return ResponseEntity.ok(ApiResponse.success(response, "Prerequisites for subject retrieved successfully", null));
    }

    @GetMapping("/dependents/{subjectId}")
    @Operation(summary = "Get all dependent subjects requiring this subject as prerequisite")
    public ResponseEntity<ApiResponse<List<PrerequisiteResponse>>> getDependentsForSubject(@PathVariable String subjectId) {
        List<PrerequisiteResponse> response = prerequisiteService.getDependentsForSubject(subjectId);
        return ResponseEntity.ok(ApiResponse.success(response, "Dependent subjects retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all prerequisite rules across institution")
    public ResponseEntity<ApiResponse<List<PrerequisiteResponse>>> getAllPrerequisites(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<PrerequisiteResponse> response = prerequisiteService.getAllPrerequisites(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All prerequisites retrieved successfully", null));
    }
}
