package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AcademicYearResponse {
    private String id;
    private String tenantId;
    private String name;
    private String code;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrent;
    private AcademicYearStatus status;
    private LocalDateTime createdAt;

    public AcademicYearResponse() {
    }

    public AcademicYearResponse(String id, String tenantId, String name, String code, LocalDate startDate, LocalDate endDate, Boolean isCurrent, AcademicYearStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.code = code;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCurrent = isCurrent;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public AcademicYearStatus getStatus() { return status; }
    public void setStatus(AcademicYearStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
