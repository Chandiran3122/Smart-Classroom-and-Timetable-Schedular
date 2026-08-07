package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.InstitutionResponse;
import com.smartclassroom.scheduler.modules.admin.dto.InstitutionUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.service.InstitutionService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/institution")
@Tag(name = "Institution Management", description = "Endpoints for institution profile, contact info, logo, and settings")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class InstitutionController {

    private final InstitutionService institutionService;

    public InstitutionController(InstitutionService institutionService) {
        this.institutionService = institutionService;
    }

    @GetMapping
    @Operation(summary = "Get current institution profile")
    public ResponseEntity<ApiResponse<InstitutionResponse>> getInstitution(@AuthenticationPrincipal CustomUserDetails userDetails) {
        InstitutionResponse response = institutionService.getInstitution(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Institution profile retrieved", null));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Operation(summary = "Get all registered institutions (Super Admin only)")
    public ResponseEntity<ApiResponse<List<InstitutionResponse>>> getAllInstitutions() {
        List<InstitutionResponse> response = institutionService.getAllInstitutions();
        return ResponseEntity.ok(ApiResponse.success(response, "All institutions retrieved", null));
    }

    @PutMapping
    @Operation(summary = "Update institution profile and contact details")
    public ResponseEntity<ApiResponse<InstitutionResponse>> updateInstitution(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody InstitutionUpdateRequest request) {
        InstitutionResponse response = institutionService.updateInstitution(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Institution profile updated", null));
    }

    @PostMapping("/deactivate")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Operation(summary = "Deactivate institution tenant (Super Admin only)")
    public ResponseEntity<ApiResponse<Void>> deactivateInstitution(@AuthenticationPrincipal CustomUserDetails userDetails) {
        institutionService.deactivateInstitution(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(null, "Institution deactivated", null));
    }
}
