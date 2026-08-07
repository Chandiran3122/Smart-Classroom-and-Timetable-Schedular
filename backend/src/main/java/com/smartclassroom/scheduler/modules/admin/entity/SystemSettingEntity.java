package com.smartclassroom.scheduler.modules.admin.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "system_settings")
public class SystemSettingEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "setting_key", nullable = false, length = 100)
    private String settingKey;

    @Column(name = "setting_value", nullable = false, columnDefinition = "TEXT")
    private String settingValue;

    private String description;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public SystemSettingEntity() {
    }

    public SystemSettingEntity(String id, String tenantId, String settingKey, String settingValue, String description, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.settingKey = settingKey;
        this.settingValue = settingValue;
        this.description = description;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getSettingKey() { return settingKey; }
    public void setSettingKey(String settingKey) { this.settingKey = settingKey; }

    public String getSettingValue() { return settingValue; }
    public void setSettingValue(String settingValue) { this.settingValue = settingValue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static SystemSettingEntityBuilder builder() {
        return new SystemSettingEntityBuilder();
    }

    public static class SystemSettingEntityBuilder {
        private String id;
        private String tenantId;
        private String settingKey;
        private String settingValue;
        private String description;
        private LocalDateTime updatedAt;

        public SystemSettingEntityBuilder id(String id) { this.id = id; return this; }
        public SystemSettingEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public SystemSettingEntityBuilder settingKey(String settingKey) { this.settingKey = settingKey; return this; }
        public SystemSettingEntityBuilder settingValue(String settingValue) { this.settingValue = settingValue; return this; }
        public SystemSettingEntityBuilder description(String description) { this.description = description; return this; }
        public SystemSettingEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public SystemSettingEntity build() {
            return new SystemSettingEntity(id, tenantId, settingKey, settingValue, description, updatedAt);
        }
    }
}
