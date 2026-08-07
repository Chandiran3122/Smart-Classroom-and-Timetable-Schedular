package com.smartclassroom.scheduler.modules.infrastructure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.infrastructure.dto.*;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomService;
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
@RequestMapping("/api/v1/infrastructure/rooms")
@Tag(name = "Room Infrastructure Management", description = "Endpoints for classrooms, lecture halls, seminar halls, auditoriums, and AI constraint exports")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Register a new room or lecture hall")
    public ResponseEntity<ApiResponse<RoomResponse>> createRoom(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RoomCreateRequest request) {
        RoomResponse response = roomService.createRoom(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Room created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update room details and facilities")
    public ResponseEntity<ApiResponse<RoomResponse>> updateRoom(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody RoomUpdateRequest request) {
        RoomResponse response = roomService.updateRoom(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Room details updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a room")
    public ResponseEntity<ApiResponse<Void>> softDeleteRoom(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        roomService.softDeleteRoom(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Room soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted room")
    public ResponseEntity<ApiResponse<RoomResponse>> restoreRoom(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        RoomResponse response = roomService.restoreRoom(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Room restored successfully", null));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update room operational status")
    public ResponseEntity<ApiResponse<RoomResponse>> updateRoomStatus(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestParam RoomStatus status) {
        RoomResponse response = roomService.updateRoomStatus(id, userDetails.getId(), status);
        return ResponseEntity.ok(ApiResponse.success(response, "Room status updated successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room profile by ID")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomById(@PathVariable String id) {
        RoomResponse response = roomService.getRoomById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Room profile retrieved", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get room profile by room code")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        RoomResponse response = roomService.getRoomByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Room profile retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all active rooms")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getAllRooms(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<RoomResponse> response = roomService.getAllRooms(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "All active rooms retrieved", null));
    }

    @GetMapping("/building/{buildingId}")
    @Operation(summary = "Get rooms by building ID")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getRoomsByBuilding(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String buildingId) {
        List<RoomResponse> response = roomService.getRoomsByBuilding(userDetails.getTenantId(), buildingId);
        return ResponseEntity.ok(ApiResponse.success(response, "Building rooms retrieved", null));
    }

    @GetMapping("/type/{roomType}")
    @Operation(summary = "Get rooms by room type")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getRoomsByType(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable RoomType roomType) {
        List<RoomResponse> response = roomService.getRoomsByType(userDetails.getTenantId(), roomType);
        return ResponseEntity.ok(ApiResponse.success(response, "Rooms by type retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter rooms with pagination")
    public ResponseEntity<ApiResponse<Page<RoomResponse>>> searchRooms(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody RoomSearchRequest request) {
        Page<RoomResponse> response = roomService.searchRooms(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Room search results retrieved", null));
    }

    @GetMapping("/{id}/ai-availability-matrix")
    @Operation(summary = "Export reusable AI Room Availability Matrix")
    public ResponseEntity<ApiResponse<RoomAvailabilityMatrix>> getRoomAvailabilityMatrix(@PathVariable String id) {
        RoomAvailabilityMatrix matrix = roomService.getRoomAvailabilityMatrix(id);
        return ResponseEntity.ok(ApiResponse.success(matrix, "Room availability matrix retrieved", null));
    }

    @GetMapping("/{id}/ai-constraint-model")
    @Operation(summary = "Export reusable AI Room Constraint Model")
    public ResponseEntity<ApiResponse<RoomConstraintModel>> getRoomConstraintModel(@PathVariable String id) {
        RoomConstraintModel model = roomService.getRoomConstraintModel(id);
        return ResponseEntity.ok(ApiResponse.success(model, "Room constraint model retrieved", null));
    }

    @GetMapping("/building/{buildingId}/ai-capacity-matrix")
    @Operation(summary = "Export reusable AI Room Capacity Matrix for building")
    public ResponseEntity<ApiResponse<RoomCapacityMatrix>> getRoomCapacityMatrix(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String buildingId) {
        RoomCapacityMatrix matrix = roomService.getRoomCapacityMatrix(userDetails.getTenantId(), buildingId);
        return ResponseEntity.ok(ApiResponse.success(matrix, "Room capacity matrix retrieved", null));
    }
}
