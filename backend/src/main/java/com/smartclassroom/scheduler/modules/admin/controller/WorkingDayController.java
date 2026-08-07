package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigRequest;
import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigResponse;
import com.smartclassroom.scheduler.modules.admin.service.WorkingDayService;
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
@RequestMapping("/api/v1/admin/working-days")
@Tag(name = "Working Days & College Timing", description = "Endpoints for configuring working days, college timing, and lunch break")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class WorkingDayController {

    private final WorkingDayService workingDayService;

    public WorkingDayController(WorkingDayService workingDayService) {
        this.workingDayService = workingDayService;
    }

    @GetMapping
    @Operation(summary = "Get working day configurations")
    public ResponseEntity<ApiResponse<List<WorkingDayConfigResponse>>> getWorkingDays(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<WorkingDayConfigResponse> response = workingDayService.getWorkingDays(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Working days configuration retrieved", null));
    }

    @PutMapping
    @Operation(summary = "Update working day configuration for a specific day")
    public ResponseEntity<ApiResponse<WorkingDayConfigResponse>> updateWorkingDay(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody WorkingDayConfigRequest request) {
        WorkingDayConfigResponse response = workingDayService.updateWorkingDay(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Working day updated", null));
    }

    @PostMapping("/init-defaults")
    @Operation(summary = "Initialize default 5-day working week structure")
    public ResponseEntity<ApiResponse<List<WorkingDayConfigResponse>>> initDefaults(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<WorkingDayConfigResponse> response = workingDayService.initializeDefaultWorkingDays(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Default working days initialized", null));
    }
}
