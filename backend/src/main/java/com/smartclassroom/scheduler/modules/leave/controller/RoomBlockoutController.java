package com.smartclassroom.scheduler.modules.leave.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutResponseDto;
import com.smartclassroom.scheduler.modules.leave.service.RoomBlockoutService;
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
@RequestMapping("/api/v1/room-blockouts")
@Tag(name = "Room & Resource Blockout Management", description = "Endpoints for scheduling room/lab maintenance and event blockout periods")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class RoomBlockoutController {

    private final RoomBlockoutService blockoutService;

    public RoomBlockoutController(RoomBlockoutService blockoutService) {
        this.blockoutService = blockoutService;
    }

    @PostMapping
    @Operation(summary = "Create a new room or laboratory maintenance/event blockout period")
    public ResponseEntity<ApiResponse<RoomBlockoutResponseDto>> createBlockout(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RoomBlockoutRequestDto request) {
        RoomBlockoutResponseDto response = blockoutService.createBlockout(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Room blockout created successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active room and laboratory blockout periods")
    public ResponseEntity<ApiResponse<List<RoomBlockoutResponseDto>>> getActiveBlockouts(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(blockoutService.getActiveBlockouts(userDetails.getTenantId()), "Active blockouts retrieved", null));
    }

    @DeleteMapping("/{blockoutId}")
    @Operation(summary = "Cancel an active room blockout period")
    public ResponseEntity<ApiResponse<Void>> cancelBlockout(@PathVariable String blockoutId) {
        blockoutService.cancelBlockout(blockoutId);
        return ResponseEntity.ok(ApiResponse.success(null, "Blockout cancelled successfully", null));
    }
}
