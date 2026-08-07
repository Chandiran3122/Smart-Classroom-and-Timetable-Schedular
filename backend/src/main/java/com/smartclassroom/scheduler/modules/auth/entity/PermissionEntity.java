package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "permissions")
public class PermissionEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    private String description;

    @Column(nullable = false, length = 50)
    private String module = "SYSTEM";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public PermissionEntity() {
    }

    public PermissionEntity(String id, String name, String description, String module, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.module = module != null ? module : "SYSTEM";
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static PermissionEntityBuilder builder() {
        return new PermissionEntityBuilder();
    }

    public static class PermissionEntityBuilder {
        private String id;
        private String name;
        private String description;
        private String module = "SYSTEM";
        private LocalDateTime createdAt;

        public PermissionEntityBuilder id(String id) { this.id = id; return this; }
        public PermissionEntityBuilder name(String name) { this.name = name; return this; }
        public PermissionEntityBuilder description(String description) { this.description = description; return this; }
        public PermissionEntityBuilder module(String module) { this.module = module; return this; }
        public PermissionEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public PermissionEntity build() {
            return new PermissionEntity(id, name, description, module, createdAt);
        }
    }
}
