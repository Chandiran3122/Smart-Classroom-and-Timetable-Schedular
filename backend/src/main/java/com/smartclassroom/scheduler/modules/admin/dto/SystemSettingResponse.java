package com.smartclassroom.scheduler.modules.admin.dto;

import java.time.LocalDateTime;

public class SystemSettingResponse {
    private String id;
    private String tenantId;
    private String settingKey;
    private String settingValue;
    private String description;
    private LocalDateTime updatedAt;

    public SystemSettingResponse() {
    }

    public SystemSettingResponse(String id, String tenantId, String settingKey, String settingValue, String description, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.settingKey = settingKey;
        this.settingValue = settingValue;
        this.description = description;
        this.updatedAt = updatedAt;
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
}
