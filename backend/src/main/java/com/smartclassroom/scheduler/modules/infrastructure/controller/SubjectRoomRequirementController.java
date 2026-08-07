package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomCompatibilityModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementResponse;
import com.smartclassroom.scheduler.modules.infrastructure.service.SubjectRoomRequirementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/infrastructure/requirements")
@Tag(name = "Subject Room Requirements", description = "Endpoints for mapping subjects to required room types, laboratory features, equipment, and minimum seating capacities")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class SubjectRoomRequirementController {

    private final SubjectRoomRequirementService requirementService;

    public SubjectRoomRequirementController(SubjectRoomRequirementService requirementService) {
        this.requirementService = requirementService;
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Set or update room requirement mapping for a subject")
    public ResponseEntity<ApiResponse<SubjectRoomRequirementResponse>> createOrUpdateRequirement(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SubjectRoomRequirementRequest request) {
        SubjectRoomRequirementResponse response = requirementService.createOrUpdateRequirement(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject room requirement saved successfully", null));
    }

    @GetMapping("/subject/{subjectId}")
    @Operation(summary = "Get room requirement mapping for a subject ID")
    public ResponseEntity<ApiResponse<SubjectRoomRequirementResponse>> getRequirementBySubject(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String subjectId) {
        SubjectRoomRequirementResponse response = requirementService.getRequirementBySubject(userDetails.getTenantId(), subjectId);
        return ResponseEntity.ok(ApiResponse.success(response, "Subject room requirement retrieved", null));
    }

    @GetMapping("/subject/{subjectId}/ai-compatibility-model")
    @Operation(summary = "Export reusable AI Subject Room Compatibility Model")
    public ResponseEntity<ApiResponse<SubjectRoomCompatibilityModel>> getSubjectRoomCompatibilityModel(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String subjectId) {
        SubjectRoomCompatibilityModel model = requirementService.getSubjectRoomCompatibilityModel(userDetails.getTenantId(), subjectId);
        return ResponseEntity.ok(ApiResponse.success(model, "Subject room compatibility model retrieved", null));
    }
}
