package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;

import java.time.LocalDateTime;

public class BatchResponse {
    private String id;
    private String tenantId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String semesterId;
    private String sectionId;
    private String code;
    private String name;
    private Integer admissionYear;
    private Integer graduationYear;
    private Integer currentStrength;
    private Integer maxStrength;
    private StructureStatus status;
    private String description;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BatchResponse() {
    }

    public BatchResponse(String id, String tenantId, String departmentId, String departmentName, String programId, String programName, String semesterId, String sectionId, String code, String name, Integer admissionYear, Integer graduationYear, Integer currentStrength, Integer maxStrength, StructureStatus status, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.programId = programId;
        this.programName = programName;
        this.semesterId = semesterId;
        this.sectionId = sectionId;
        this.code = code;
        this.name = name;
        this.admissionYear = admissionYear;
        this.graduationYear = graduationYear;
        this.currentStrength = currentStrength;
        this.maxStrength = maxStrength;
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

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSectionId() { return sectionId; }
    public void setSectionId(String sectionId) { this.sectionId = sectionId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAdmissionYear() { return admissionYear; }
    public void setAdmissionYear(Integer admissionYear) { this.admissionYear = admissionYear; }

    public Integer getGraduationYear() { return graduationYear; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }

    public Integer getCurrentStrength() { return currentStrength; }
    public void setCurrentStrength(Integer currentStrength) { this.currentStrength = currentStrength; }

    public Integer getMaxStrength() { return maxStrength; }
    public void setMaxStrength(Integer maxStrength) { this.maxStrength = maxStrength; }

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
