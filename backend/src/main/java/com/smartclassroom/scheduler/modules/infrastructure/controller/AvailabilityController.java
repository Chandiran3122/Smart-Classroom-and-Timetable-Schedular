package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityResponse;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomAvailabilityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/infrastructure/availability")
@Tag(name = "Room Availability Management", description = "Endpoints for configuring room weekly time slot grids, blocked windows, and emergency closures")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class AvailabilityController {

    private final RoomAvailabilityService availabilityService;

    public AvailabilityController(RoomAvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PutMapping("/room/{roomId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Set weekly time slot availability grid for a room")
    public ResponseEntity<ApiResponse<List<RoomAvailabilityResponse>>> setRoomAvailability(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String roomId,
            @Valid @RequestBody List<RoomAvailabilityRequest> requests) {
        List<RoomAvailabilityResponse> response = availabilityService.setRoomAvailability(roomId, userDetails.getId(), requests);
        return ResponseEntity.ok(ApiResponse.success(response, "Room availability grid updated successfully", null));
    }

    @GetMapping("/room/{roomId}")
    @Operation(summary = "Get weekly time slot availability grid for a room")
    public ResponseEntity<ApiResponse<List<RoomAvailabilityResponse>>> getRoomAvailability(@PathVariable String roomId) {
        List<RoomAvailabilityResponse> response = availabilityService.getRoomAvailability(roomId);
        return ResponseEntity.ok(ApiResponse.success(response, "Room availability grid retrieved", null));
    }
}
