package com.smartclassroom.scheduler.modules.admin.dto;

import java.time.LocalDateTime;

public class RecentActivityDto {
    private String id;
    private String action;
    private String entityName;
    private String userId;
    private String details;
    private LocalDateTime timestamp;

    public RecentActivityDto() {
    }

    public RecentActivityDto(String id, String action, String entityName, String userId, String details, LocalDateTime timestamp) {
        this.id = id;
        this.action = action;
        this.entityName = entityName;
        this.userId = userId;
        this.details = details;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getEntityName() { return entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
