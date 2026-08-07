package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AcademicTermResponse {
    private String id;
    private String tenantId;
    private String academicYearId;
    private String academicYearName;
    private String code;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private TermType termType;
    private Boolean isCurrent;
    private StructureStatus status;
    private String description;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AcademicTermResponse() {
    }

    public AcademicTermResponse(String id, String tenantId, String academicYearId, String academicYearName, String code, String name, LocalDate startDate, LocalDate endDate, TermType termType, Boolean isCurrent, StructureStatus status, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.academicYearId = academicYearId;
        this.academicYearName = academicYearName;
        this.code = code;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.termType = termType;
        this.isCurrent = isCurrent;
        this.status = status;
        this.description = description;
        this.isDeleted = isDeleted;
        this.deletedAt = deletedAt;
        this.deletedBy = deletedBy;
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getAcademicYearName() { return academicYearName; }
    public void setAcademicYearName(String academicYearName) { this.academicYearName = academicYearName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public TermType getTermType() { return termType; }
    public void setTermType(TermType termType) { this.termType = termType; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
