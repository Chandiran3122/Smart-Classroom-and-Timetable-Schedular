package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.dto.RoleResponse;

import java.util.List;

public interface RoleService {
    List<RoleResponse> getAllRoles();
    RoleResponse getRoleByName(String name);
    RoleResponse assignPermissionsToRole(String roleId, List<String> permissionIds);
}
