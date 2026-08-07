package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.service.BuildingService;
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
@RequestMapping("/api/v1/infrastructure/buildings")
@Tag(name = "Building Infrastructure Management", description = "Endpoints for university campus buildings and floor plans")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class BuildingController {

    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Register a new building")
    public ResponseEntity<ApiResponse<BuildingResponse>> createBuilding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody BuildingCreateRequest request) {
        BuildingResponse response = buildingService.createBuilding(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Building created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update building details")
    public ResponseEntity<ApiResponse<BuildingResponse>> updateBuilding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody BuildingUpdateRequest request) {
        BuildingResponse response = buildingService.updateBuilding(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Building updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a building")
    public ResponseEntity<ApiResponse<Void>> softDeleteBuilding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        buildingService.softDeleteBuilding(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Building soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted building")
    public ResponseEntity<ApiResponse<BuildingResponse>> restoreBuilding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        BuildingResponse response = buildingService.restoreBuilding(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Building restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get building profile by ID")
    public ResponseEntity<ApiResponse<BuildingResponse>> getBuildingById(@PathVariable String id) {
        BuildingResponse response = buildingService.getBuildingById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Building profile retrieved", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get building profile by building code")
    public ResponseEntity<ApiResponse<BuildingResponse>> getBuildingByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        BuildingResponse response = buildingService.getBuildingByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Building profile retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all active buildings")
    public ResponseEntity<ApiResponse<List<BuildingResponse>>> getAllBuildings(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<BuildingResponse> response = buildingService.getAllBuildings(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All active buildings retrieved", null));
    }
}
