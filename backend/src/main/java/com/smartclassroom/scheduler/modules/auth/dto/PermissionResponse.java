package com.smartclassroom.scheduler.modules.auth.dto;

public class PermissionResponse {
    private String id;
    private String name;
    private String description;
    private String module;

    public PermissionResponse() {
    }

    public PermissionResponse(String id, String name, String description, String module) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.module = module;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }
}
