package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.service.AuditService;
import com.smartclassroom.scheduler.modules.auth.entity.LoginHistoryEntity;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/audit-logs")
@Tag(name = "Audit Logging & Login History", description = "Endpoints for inspecting system audit logs and login activities")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/login-history")
    @Operation(summary = "Get login history audit records with pagination")
    public ResponseEntity<ApiResponse<Page<LoginHistoryEntity>>> getLoginHistory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LoginHistoryEntity> response = auditService.getLoginHistory(userDetails.getTenantId(), pageable);
        return ResponseEntity.ok(ApiResponse.success(response, "Login history retrieved", null));
    }
}
