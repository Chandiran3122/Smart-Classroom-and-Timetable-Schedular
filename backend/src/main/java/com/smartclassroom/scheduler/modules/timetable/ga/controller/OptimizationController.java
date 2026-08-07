package com.smartclassroom.scheduler.modules.timetable.ga.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.*;
import com.smartclassroom.scheduler.modules.timetable.ga.service.OptimizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/engine/optimization")
@Tag(name = "GA Timetable Optimization Engine", description = "Endpoints for starting, tracking, reporting, cancelling, and generating timetables from AI optimization runs")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class OptimizationController {

    private final OptimizationService optimizationService;

    public OptimizationController(OptimizationService optimizationService) {
        this.optimizationService = optimizationService;
    }

    @PostMapping("/start")
    @Operation(summary = "Start parallel Genetic Algorithm timetable optimization job")
    public ResponseEntity<ApiResponse<OptimizationProgressResponse>> startOptimization(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody OptimizationRequest request) {
        OptimizationProgressResponse response = optimizationService.startOptimization(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(ApiResponse.success(response, "GA timetable optimization job started", null));
    }

    @GetMapping("/jobs/{jobId}/progress")
    @Operation(summary = "Get real-time progress and generation telemetry of optimization job")
    public ResponseEntity<ApiResponse<OptimizationProgressResponse>> getOptimizationProgress(@PathVariable String jobId) {
        return ResponseEntity.ok(ApiResponse.success(optimizationService.getOptimizationProgress(jobId), "Optimization progress retrieved", null));
    }

    @GetMapping("/jobs/{jobId}/result")
    @Operation(summary = "Get final optimization result report including constraint satisfaction and fitness trends")
    public ResponseEntity<ApiResponse<OptimizationResultResponse>> getOptimizationResult(@PathVariable String jobId) {
        return ResponseEntity.ok(ApiResponse.success(optimizationService.getOptimizationResult(jobId), "Optimization result retrieved", null));
    }

    @PostMapping("/jobs/{jobId}/cancel")
    @Operation(summary = "Cancel an in-flight GA optimization job")
    public ResponseEntity<ApiResponse<Void>> cancelOptimization(@PathVariable String jobId) {
        optimizationService.cancelOptimization(jobId);
        return ResponseEntity.ok(ApiResponse.success(null, "Optimization job cancellation requested", null));
    }

    @PostMapping("/jobs/{jobId}/generate-timetable")
    @Operation(summary = "Convert best chromosome solution from job into active database timetable entries")
    public ResponseEntity<ApiResponse<TimetableGenerationResponse>> generateBestTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String jobId) {
        TimetableGenerationResponse response = optimizationService.generateBestTimetable(jobId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Best timetable generated and entries persisted successfully", null));
    }
}
