package com.smartclassroom.scheduler.modules.auth.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.dto.PermissionResponse;
import com.smartclassroom.scheduler.modules.auth.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/permissions")
@Tag(name = "Permission Management", description = "Endpoints for viewing and managing granular system permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Get all registered system permissions")
    public ResponseEntity<ApiResponse<List<PermissionResponse>>> getAllPermissions() {
        List<PermissionResponse> response = permissionService.getAllPermissions();
        return ResponseEntity.ok(ApiResponse.success(response, "Permissions retrieved", null));
    }

    @GetMapping("/module/{module}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Get permissions filtered by module")
    public ResponseEntity<ApiResponse<List<PermissionResponse>>> getPermissionsByModule(@PathVariable String module) {
        List<PermissionResponse> response = permissionService.getPermissionsByModule(module);
        return ResponseEntity.ok(ApiResponse.success(response, "Module permissions retrieved", null));
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Operation(summary = "Create a new system permission")
    public ResponseEntity<ApiResponse<PermissionResponse>> createPermission(
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam(defaultValue = "SYSTEM") String module) {
        PermissionResponse response = permissionService.createPermission(name, description, module);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Permission created", null));
    }
}
