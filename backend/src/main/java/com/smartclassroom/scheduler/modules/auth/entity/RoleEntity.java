package com.smartclassroom.scheduler.modules.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class RoleEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    private String description;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "role_permissions",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<PermissionEntity> permissions = new HashSet<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public RoleEntity() {
    }

    public RoleEntity(String id, String name, String description, Set<PermissionEntity> permissions, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.permissions = permissions != null ? permissions : new HashSet<>();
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

    public Set<PermissionEntity> getPermissions() { return permissions; }
    public void setPermissions(Set<PermissionEntity> permissions) { this.permissions = permissions; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static RoleEntityBuilder builder() {
        return new RoleEntityBuilder();
    }

    public static class RoleEntityBuilder {
        private String id;
        private String name;
        private String description;
        private Set<PermissionEntity> permissions = new HashSet<>();
        private LocalDateTime createdAt;

        public RoleEntityBuilder id(String id) { this.id = id; return this; }
        public RoleEntityBuilder name(String name) { this.name = name; return this; }
        public RoleEntityBuilder description(String description) { this.description = description; return this; }
        public RoleEntityBuilder permissions(Set<PermissionEntity> permissions) { this.permissions = permissions; return this; }
        public RoleEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public RoleEntity build() {
            return new RoleEntity(id, name, description, permissions, createdAt);
        }
    }
}
