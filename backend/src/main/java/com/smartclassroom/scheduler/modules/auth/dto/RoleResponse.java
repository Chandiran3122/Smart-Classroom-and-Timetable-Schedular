package com.smartclassroom.scheduler.modules.auth.dto;

import java.util.List;

public class RoleResponse {
    private String id;
    private String name;
    private String description;
    private List<PermissionResponse> permissions;

    public RoleResponse() {
    }

    public RoleResponse(String id, String name, String description, List<PermissionResponse> permissions) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.permissions = permissions;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<PermissionResponse> getPermissions() { return permissions; }
    public void setPermissions(List<PermissionResponse> permissions) { this.permissions = permissions; }
}
