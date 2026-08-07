package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentConstraintModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.service.EquipmentService;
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
@RequestMapping("/api/v1/infrastructure/equipment")
@Tag(name = "Equipment & Asset Management", description = "Endpoints for room projectors, smart boards, computers, lab equipment, and serial/asset tracking")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Register a new equipment asset")
    public ResponseEntity<ApiResponse<EquipmentResponse>> createEquipment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody EquipmentCreateRequest request) {
        EquipmentResponse response = equipmentService.createEquipment(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Equipment created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update equipment asset details or room assignment")
    public ResponseEntity<ApiResponse<EquipmentResponse>> updateEquipment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody EquipmentUpdateRequest request) {
        EquipmentResponse response = equipmentService.updateEquipment(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Equipment details updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Delete an equipment asset record")
    public ResponseEntity<ApiResponse<Void>> deleteEquipment(@PathVariable String id) {
        equipmentService.deleteEquipment(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Equipment record deleted successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get equipment details by ID")
    public ResponseEntity<ApiResponse<EquipmentResponse>> getEquipmentById(@PathVariable String id) {
        EquipmentResponse response = equipmentService.getEquipmentById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Equipment details retrieved", null));
    }

    @GetMapping("/asset/{assetNumber}")
    @Operation(summary = "Get equipment details by asset number")
    public ResponseEntity<ApiResponse<EquipmentResponse>> getEquipmentByAssetNumber(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String assetNumber) {
        EquipmentResponse response = equipmentService.getEquipmentByAssetNumber(userDetails.getTenantId(), assetNumber);
        return ResponseEntity.ok(ApiResponse.success(response, "Equipment details retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all equipment assets")
    public ResponseEntity<ApiResponse<List<EquipmentResponse>>> getAllEquipment(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<EquipmentResponse> response = equipmentService.getAllEquipment(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All equipment assets retrieved", null));
    }

    @GetMapping("/room/{roomId}")
    @Operation(summary = "Get equipment assigned to a specific room ID")
    public ResponseEntity<ApiResponse<List<EquipmentResponse>>> getEquipmentByRoom(@PathVariable String roomId) {
        List<EquipmentResponse> response = equipmentService.getEquipmentByRoom(roomId);
        return ResponseEntity.ok(ApiResponse.success(response, "Room equipment retrieved", null));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get equipment by category")
    public ResponseEntity<ApiResponse<List<EquipmentResponse>>> getEquipmentByCategory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable EquipmentCategory category) {
        List<EquipmentResponse> response = equipmentService.getEquipmentByCategory(userDetails.getTenantId(), category);
        return ResponseEntity.ok(ApiResponse.success(response, "Equipment by category retrieved", null));
    }

    @GetMapping("/room/{roomId}/ai-constraint-model")
    @Operation(summary = "Export reusable AI Equipment Constraint Model for room")
    public ResponseEntity<ApiResponse<EquipmentConstraintModel>> getEquipmentConstraintModel(@PathVariable String roomId) {
        EquipmentConstraintModel model = equipmentService.getEquipmentConstraintModel(roomId);
        return ResponseEntity.ok(ApiResponse.success(model, "Equipment constraint model retrieved", null));
    }
}
