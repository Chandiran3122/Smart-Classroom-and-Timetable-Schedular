package com.smartclassroom.scheduler.modules.structure.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.service.BatchService;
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
@RequestMapping("/api/v1/batches")
@Tag(name = "Batch Management", description = "Endpoints for managing student admission batches, graduation tracks, and intake cohorts")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class BatchController {

    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new batch")
    public ResponseEntity<ApiResponse<BatchResponse>> createBatch(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody BatchCreateRequest request) {
        BatchResponse response = batchService.createBatch(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Batch created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update batch details")
    public ResponseEntity<ApiResponse<BatchResponse>> updateBatch(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody BatchUpdateRequest request) {
        BatchResponse response = batchService.updateBatch(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Batch updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a batch")
    public ResponseEntity<ApiResponse<Void>> softDeleteBatch(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        batchService.softDeleteBatch(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Batch soft-deleted successfully", null));
    }

    @PostMapping("/{id}/restore")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Restore a soft-deleted batch")
    public ResponseEntity<ApiResponse<BatchResponse>> restoreBatch(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        BatchResponse response = batchService.restoreBatch(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(response, "Batch restored successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get batch details by ID")
    public ResponseEntity<ApiResponse<BatchResponse>> getBatchById(@PathVariable String id) {
        BatchResponse response = batchService.getBatchById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Batch retrieved successfully", null));
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Get batch details by code")
    public ResponseEntity<ApiResponse<BatchResponse>> getBatchByCode(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String code) {
        BatchResponse response = batchService.getBatchByCode(userDetails.getTenantId(), code);
        return ResponseEntity.ok(ApiResponse.success(response, "Batch retrieved successfully", null));
    }

    @GetMapping
    @Operation(summary = "Get all active batches in institution")
    public ResponseEntity<ApiResponse<List<BatchResponse>>> getAllBatches(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<BatchResponse> response = batchService.getAllBatches(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Batches retrieved successfully", null));
    }

    @GetMapping("/program/{programId}")
    @Operation(summary = "Get all batches by program ID")
    public ResponseEntity<ApiResponse<List<BatchResponse>>> getBatchesByProgram(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String programId) {
        List<BatchResponse> response = batchService.getBatchesByProgram(userDetails.getTenantId(), programId);
        return ResponseEntity.ok(ApiResponse.success(response, "Batches by program retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced multi-criteria search and filter batches with pagination")
    public ResponseEntity<ApiResponse<Page<BatchResponse>>> searchBatches(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody BatchSearchRequest request) {
        Page<BatchResponse> response = batchService.searchBatches(userDetails.getTenantId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Batch search results retrieved", null));
    }
}
