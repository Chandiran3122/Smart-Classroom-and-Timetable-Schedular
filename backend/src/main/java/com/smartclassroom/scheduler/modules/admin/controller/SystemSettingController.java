package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingRequest;
import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingResponse;
import com.smartclassroom.scheduler.modules.admin.service.SystemSettingService;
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
@RequestMapping("/api/v1/admin/settings")
@Tag(name = "System Settings Management", description = "Endpoints for dynamic institutional rules and application configuration")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class SystemSettingController {

    private final SystemSettingService systemSettingService;

    public SystemSettingController(SystemSettingService systemSettingService) {
        this.systemSettingService = systemSettingService;
    }

    @GetMapping
    @Operation(summary = "Get all system settings")
    public ResponseEntity<ApiResponse<List<SystemSettingResponse>>> getAllSettings(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<SystemSettingResponse> response = systemSettingService.getAllSettings(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "System settings retrieved", null));
    }

    @GetMapping("/{key}")
    @Operation(summary = "Get setting value by key")
    public ResponseEntity<ApiResponse<SystemSettingResponse>> getSettingByKey(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String key) {
        SystemSettingResponse response = systemSettingService.getSettingByKey(userDetails.getTenantId(), key);
        return ResponseEntity.ok(ApiResponse.success(response, "System setting retrieved", null));
    }

    @PutMapping
    @Operation(summary = "Update or create system setting")
    public ResponseEntity<ApiResponse<SystemSettingResponse>> updateSetting(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody SystemSettingRequest request) {
        SystemSettingResponse response = systemSettingService.updateSetting(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "System setting updated", null));
    }
}
