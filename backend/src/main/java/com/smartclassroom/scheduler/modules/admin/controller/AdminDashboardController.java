package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.AdminDashboardStatsDto;
import com.smartclassroom.scheduler.modules.admin.dto.SystemHealthDto;
import com.smartclassroom.scheduler.modules.admin.service.AdminDashboardService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
@Tag(name = "Admin Dashboard & System Telemetry", description = "Endpoints for retrieving enterprise dashboard statistics and real-time health telemetry")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/dashboard-stats")
    @Operation(summary = "Get central admin dashboard statistics and metrics")
    public ResponseEntity<ApiResponse<AdminDashboardStatsDto>> getDashboardStats(@AuthenticationPrincipal CustomUserDetails userDetails) {
        String tenantId = (userDetails != null && userDetails.getTenantId() != null) ? userDetails.getTenantId() : "default-tenant";
        AdminDashboardStatsDto stats = adminDashboardService.getDashboardStats(tenantId);
        return ResponseEntity.ok(ApiResponse.success(stats, "Dashboard statistics retrieved", null));
    }

    @GetMapping("/telemetry-health")
    @Operation(summary = "Get system health telemetry (Database, Redis, CPU, Memory, Disk)")
    public ResponseEntity<ApiResponse<SystemHealthDto>> getSystemHealth() {
        SystemHealthDto health = adminDashboardService.getSystemHealth();
        return ResponseEntity.ok(ApiResponse.success(health, "System health telemetry retrieved", null));
    }
}
