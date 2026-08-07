package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceResponse;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomMaintenanceService;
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
@RequestMapping("/api/v1/infrastructure/maintenance")
@Tag(name = "Room Maintenance Scheduling", description = "Endpoints for room maintenance blackout windows, repair schedules, and operational status updates")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class MaintenanceController {

    private final RoomMaintenanceService maintenanceService;

    public MaintenanceController(RoomMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping("/room/{roomId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Schedule a room maintenance blackout window")
    public ResponseEntity<ApiResponse<RoomMaintenanceResponse>> scheduleMaintenance(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String roomId,
            @Valid @RequestBody RoomMaintenanceRequest request) {
        RoomMaintenanceResponse response = maintenanceService.scheduleMaintenance(roomId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Room maintenance scheduled successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update maintenance record or complete maintenance")
    public ResponseEntity<ApiResponse<RoomMaintenanceResponse>> updateMaintenance(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody RoomMaintenanceRequest request) {
        RoomMaintenanceResponse response = maintenanceService.updateMaintenance(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Maintenance record updated successfully", null));
    }

    @GetMapping("/room/{roomId}")
    @Operation(summary = "Get all maintenance records for a room ID")
    public ResponseEntity<ApiResponse<List<RoomMaintenanceResponse>>> getMaintenanceByRoom(@PathVariable String roomId) {
        List<RoomMaintenanceResponse> response = maintenanceService.getMaintenanceByRoom(roomId);
        return ResponseEntity.ok(ApiResponse.success(response, "Room maintenance records retrieved", null));
    }
}
