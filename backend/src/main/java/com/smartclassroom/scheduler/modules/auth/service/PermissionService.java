package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.dto.PermissionResponse;

import java.util.List;

public interface PermissionService {
    List<PermissionResponse> getAllPermissions();
    List<PermissionResponse> getPermissionsByModule(String module);
    PermissionResponse createPermission(String name, String description, String module);
}
