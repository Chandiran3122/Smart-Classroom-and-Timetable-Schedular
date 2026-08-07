package com.smartclassroom.scheduler.modules.leave.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.leave.dto.*;
import com.smartclassroom.scheduler.modules.leave.service.DynamicRegenerationService;
import com.smartclassroom.scheduler.modules.leave.service.FacultySubstitutionService;
import com.smartclassroom.scheduler.modules.leave.service.RegenerationService;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/substitutions")
@Tag(name = "Faculty Substitution Management", description = "Endpoints for finding candidates, assigning substitutes, and dynamically regenerating daily schedules")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class FacultySubstitutionController {

    private final SubstituteFinderEngine substituteFinderEngine;
    private final FacultySubstitutionService substitutionService;
    private final DynamicRegenerationService dynamicRegenerationService;
    private final RegenerationService regenerationService;

    public FacultySubstitutionController(SubstituteFinderEngine substituteFinderEngine,
                                         FacultySubstitutionService substitutionService,
                                         DynamicRegenerationService dynamicRegenerationService,
                                         RegenerationService regenerationService) {
        this.substituteFinderEngine = substituteFinderEngine;
        this.substitutionService = substitutionService;
        this.dynamicRegenerationService = dynamicRegenerationService;
        this.regenerationService = regenerationService;
    }

    @GetMapping("/candidates")
    @Operation(summary = "Find qualified substitute faculty candidates for a specific session and target date")
    public ResponseEntity<ApiResponse<List<SubstituteCandidateDto>>> findCandidates(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam String subjectId,
            @RequestParam String timeSlotId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate targetDate,
            @RequestParam String originalFacultyId) {
        List<SubstituteCandidateDto> candidates = substituteFinderEngine.findQualifiedSubstitutes(
                userDetails.getTenantId(), subjectId, timeSlotId, targetDate, originalFacultyId
        );
        return ResponseEntity.ok(ApiResponse.success(candidates, "Substitute candidates retrieved", null));
    }

    @PostMapping("/assign")
    @Operation(summary = "Assign a substitute faculty member to a timetable session")
    public ResponseEntity<ApiResponse<SubstitutionAssignmentDto>> assignSubstitute(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SubstitutionAssignmentDto dto) {
        SubstitutionAssignmentDto result = substitutionService.assignSubstitute(userDetails.getTenantId(), userDetails.getId(), dto);
        return ResponseEntity.ok(ApiResponse.success(result, "Substitute assigned successfully", null));
    }

    @PostMapping("/regenerate-daily")
    @Operation(summary = "Dynamically regenerate single-day timetable schedule for leave or blockouts")
    public ResponseEntity<ApiResponse<DynamicRegenerationResponseDto>> regenerateDailySchedule(
            @Valid @RequestBody DynamicRegenerationRequestDto request) {
        DynamicRegenerationResponseDto response = dynamicRegenerationService.regenerateDailySchedule(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Daily schedule regenerated", null));
    }

    @PostMapping("/preview-regeneration")
    @Operation(summary = "Preview dynamic timetable regeneration for leave/closures")
    public ResponseEntity<ApiResponse<RegenerationPreviewResponse>> previewRegeneration(
            @Valid @RequestBody RegenerationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(regenerationService.previewRegeneration(request), "Regeneration preview generated", null));
    }

    @PostMapping("/confirm-regeneration")
    @Operation(summary = "Confirm and execute dynamic timetable regeneration")
    public ResponseEntity<ApiResponse<DynamicRegenerationResponseDto>> confirmRegeneration(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RegenerationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(regenerationService.confirmRegeneration(userDetails.getTenantId(), userDetails.getId(), request), "Regeneration confirmed", null));
    }

    @PostMapping("/rollback-regeneration/{snapshotId}")
    @Operation(summary = "Rollback timetable regeneration to a specific snapshot")
    public ResponseEntity<ApiResponse<Void>> rollbackRegeneration(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String snapshotId) {
        regenerationService.rollbackRegeneration(userDetails.getTenantId(), snapshotId);
        return ResponseEntity.ok(ApiResponse.success(null, "Timetable rolled back successfully", null));
    }
}
