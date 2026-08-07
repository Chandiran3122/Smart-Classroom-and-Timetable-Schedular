package com.smartclassroom.scheduler.modules.leave.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.leave.dto.*;
import com.smartclassroom.scheduler.modules.leave.service.ApprovalService;
import com.smartclassroom.scheduler.modules.leave.service.LeaveService;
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
@RequestMapping("/api/v1/leaves")
@Tag(name = "Faculty Leave Management", description = "Endpoints for submitting, approving, rejecting, and tracking faculty leave requests")
public class FacultyLeaveController {

    private final LeaveService leaveService;
    private final ApprovalService approvalService;

    public FacultyLeaveController(LeaveService leaveService, ApprovalService approvalService) {
        this.leaveService = leaveService;
        this.approvalService = approvalService;
    }

    @PostMapping("/apply")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Submit a new faculty leave request (Planned or Emergency)")
    public ResponseEntity<ApiResponse<LeaveResponseDto>> applyLeave(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody LeaveRequestDto request) {
        LeaveResponseDto response = leaveService.applyLeave(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Leave request submitted successfully", null));
    }

    @PostMapping("/approve")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Approve a pending faculty leave request")
    public ResponseEntity<ApiResponse<LeaveResponseDto>> approveLeave(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody LeaveApprovalDTO approval) {
        LeaveResponseDto response = approvalService.processApproval(userDetails.getId(), approval);
        return ResponseEntity.ok(ApiResponse.success(response, "Leave request approved successfully", null));
    }

    @GetMapping("/balances/{facultyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Get leave balances for a specific faculty member")
    public ResponseEntity<ApiResponse<List<LeaveBalanceResponse>>> getLeaveBalances(@PathVariable String facultyId) {
        return ResponseEntity.ok(ApiResponse.success(leaveService.getLeaveBalances(facultyId), "Leave balances retrieved", null));
    }
}
