package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearResponse;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.service.AcademicYearService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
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
@RequestMapping("/api/v1/admin/academic-years")
@Tag(name = "Academic Year Management", description = "Endpoints for managing institution academic years and terms")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class AcademicYearController {

    private final AcademicYearService academicYearService;

    public AcademicYearController(AcademicYearService academicYearService) {
        this.academicYearService = academicYearService;
    }

    @PostMapping
    @Operation(summary = "Create a new academic year")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> createAcademicYear(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody AcademicYearCreateRequest request) {
        AcademicYearResponse response = academicYearService.createAcademicYear(userDetails.getTenantId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Academic year created", null));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update academic year details")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> updateAcademicYear(
            @PathVariable String id,
            @RequestBody AcademicYearUpdateRequest request) {
        AcademicYearResponse response = academicYearService.updateAcademicYear(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic year updated", null));
    }

    @PostMapping("/{id}/set-current")
    @Operation(summary = "Set specified academic year as current active year")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> setCurrentAcademicYear(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        AcademicYearResponse response = academicYearService.setCurrentAcademicYear(userDetails.getTenantId(), id);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic year set as current", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get academic year by ID")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> getAcademicYearById(@PathVariable String id) {
        AcademicYearResponse response = academicYearService.getAcademicYearById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Academic year retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all academic years for institution")
    public ResponseEntity<ApiResponse<List<AcademicYearResponse>>> getAllAcademicYears(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<AcademicYearResponse> response = academicYearService.getAllAcademicYears(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Academic years retrieved", null));
    }

    @GetMapping("/current")
    @Operation(summary = "Get current active academic year")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> getCurrentAcademicYear(@AuthenticationPrincipal CustomUserDetails userDetails) {
        AcademicYearResponse response = academicYearService.getCurrentAcademicYear(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Current academic year retrieved", null));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an academic year")
    public ResponseEntity<ApiResponse<Void>> deleteAcademicYear(@PathVariable String id) {
        academicYearService.deleteAcademicYear(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Academic year deleted", null));
    }
}
