package com.smartclassroom.scheduler.modules.scheduling.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "rule_configurations")
public class RuleConfigurationEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "rule_code", nullable = false, length = 100)
    private String ruleCode;

    @Column(name = "rule_name", nullable = false)
    private String ruleName;

    @Column(name = "rule_type", nullable = false, length = 20)
    private String ruleType = "HARD"; // HARD or SOFT

    @Column(nullable = false)
    private Integer weight = 10;

    @Column(name = "is_enabled", nullable = false)
    private Boolean isEnabled = true;

    @Column(length = 500)
    private String description;

    @Column(name = "parameters_json", columnDefinition = "JSON")
    private String parametersJson;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public RuleConfigurationEntity() {
    }

    public RuleConfigurationEntity(String id, String tenantId, String ruleCode, String ruleName, String ruleType, Integer weight, Boolean isEnabled, String description, String parametersJson, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.ruleCode = ruleCode;
        this.ruleName = ruleName;
        this.ruleType = ruleType != null ? ruleType : "HARD";
        this.weight = weight != null ? weight : 10;
        this.isEnabled = isEnabled != null ? isEnabled : true;
        this.description = description;
        this.parametersJson = parametersJson;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getRuleCode() { return ruleCode; }
    public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }

    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }

    public String getRuleType() { return ruleType; }
    public void setRuleType(String ruleType) { this.ruleType = ruleType; }

    public Integer getWeight() { return weight; }
    public void setWeight(Integer weight) { this.weight = weight; }

    public Boolean getIsEnabled() { return isEnabled; }
    public void setIsEnabled(Boolean isEnabled) { this.isEnabled = isEnabled; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getParametersJson() { return parametersJson; }
    public void setParametersJson(String parametersJson) { this.parametersJson = parametersJson; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static RuleConfigurationEntityBuilder builder() {
        return new RuleConfigurationEntityBuilder();
    }

    public static class RuleConfigurationEntityBuilder {
        private String id;
        private String tenantId;
        private String ruleCode;
        private String ruleName;
        private String ruleType = "HARD";
        private Integer weight = 10;
        private Boolean isEnabled = true;
        private String description;
        private String parametersJson;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public RuleConfigurationEntityBuilder id(String id) { this.id = id; return this; }
        public RuleConfigurationEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public RuleConfigurationEntityBuilder ruleCode(String ruleCode) { this.ruleCode = ruleCode; return this; }
        public RuleConfigurationEntityBuilder ruleName(String ruleName) { this.ruleName = ruleName; return this; }
        public RuleConfigurationEntityBuilder ruleType(String ruleType) { this.ruleType = ruleType; return this; }
        public RuleConfigurationEntityBuilder weight(Integer weight) { this.weight = weight; return this; }
        public RuleConfigurationEntityBuilder isEnabled(Boolean isEnabled) { this.isEnabled = isEnabled; return this; }
        public RuleConfigurationEntityBuilder description(String description) { this.description = description; return this; }
        public RuleConfigurationEntityBuilder parametersJson(String parametersJson) { this.parametersJson = parametersJson; return this; }
        public RuleConfigurationEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RuleConfigurationEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public RuleConfigurationEntity build() {
            return new RuleConfigurationEntity(id, tenantId, ruleCode, ruleName, ruleType, weight, isEnabled, description, parametersJson, createdAt, updatedAt);
        }
    }
}
