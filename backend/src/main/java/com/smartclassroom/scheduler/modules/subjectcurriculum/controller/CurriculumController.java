package com.smartclassroom.scheduler.modules.subjectcurriculum.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.CurriculumService;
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
@RequestMapping("/api/v1/curriculums")
@Tag(name = "Curriculum Management", description = "Endpoints for managing degree curriculums, regulations, and subject mappings")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class CurriculumController {

    private final CurriculumService curriculumService;

    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new curriculum regulation")
    public ResponseEntity<ApiResponse<CurriculumResponse>> createCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody CurriculumCreateRequest request) {
        CurriculumResponse response = curriculumService.createCurriculum(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Curriculum created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update curriculum details")
    public ResponseEntity<ApiResponse<CurriculumResponse>> updateCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody CurriculumUpdateRequest request) {
        CurriculumResponse response = curriculumService.updateCurriculum(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculum updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a curriculum")
    public ResponseEntity<ApiResponse<Void>> softDeleteCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        curriculumService.softDeleteCurriculum(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Curriculum soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted curriculum")
    public ResponseEntity<ApiResponse<CurriculumResponse>> restoreCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        CurriculumResponse response = curriculumService.restoreCurriculum(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculum restored successfully", null));
    }

    @PostMapping("/{id}/subjects")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Add a subject mapping to a curriculum semester track")
    public ResponseEntity<ApiResponse<CurriculumResponse>> addSubjectToCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @Valid @RequestBody CurriculumSubjectRequest request) {
        CurriculumResponse response = curriculumService.addSubjectToCurriculum(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject added to curriculum successfully", null));
    }

    @DeleteMapping("/{id}/subjects/{subjectId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Remove a subject mapping from a curriculum")
    public ResponseEntity<ApiResponse<CurriculumResponse>> removeSubjectFromCurriculum(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @PathVariable String subjectId) {
        CurriculumResponse response = curriculumService.removeSubjectFromCurriculum(id, subjectId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Subject removed from curriculum successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get curriculum details by ID")
    public ResponseEntity<ApiResponse<CurriculumResponse>> getCurriculumById(@PathVariable String id) {
        CurriculumResponse response = curriculumService.getCurriculumById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculum retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get curriculum details by code")
    public ResponseEntity<ApiResponse<CurriculumResponse>> getCurriculumByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        CurriculumResponse response = curriculumService.getCurriculumByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculum retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active curriculums in institution")
    public ResponseEntity<ApiResponse<List<CurriculumResponse>>> getAllCurriculums(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<CurriculumResponse> response = curriculumService.getAllCurriculums(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculums retrieved successfully", null));
    }

    @GetMapping("/program/{programId}")
    @Operation(summary = "Get curriculums by program ID")
    public ResponseEntity<ApiResponse<List<CurriculumResponse>>> getCurriculumsByProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String programId) {
        List<CurriculumResponse> response = curriculumService.getCurriculumsByProgram(userDetails.getTenantId(), programId);
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculums by program retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter curriculums with pagination")
    public ResponseEntity<ApiResponse<Page<CurriculumResponse>>> searchCurriculums(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody CurriculumSearchRequest request) {
        Page<CurriculumResponse> response = curriculumService.searchCurriculums(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Curriculum search results retrieved", null));
    }
}
