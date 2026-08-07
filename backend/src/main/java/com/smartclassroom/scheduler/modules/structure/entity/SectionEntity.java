package com.smartclassroom.scheduler.modules.structure.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sections")
public class SectionEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(name = "academic_year_id", length = 36)
    private String academicYearId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "max_capacity", nullable = false)
    private Integer maxCapacity = 60;

    @Column(name = "current_capacity", nullable = false)
    private Integer currentCapacity = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StructureStatus status = StructureStatus.ACTIVE;

    @Column(length = 500)
    private String description;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by", length = 36)
    private String deletedBy;

    @Column(name = "created_by", length = 36)
    private String createdBy;

    @Column(name = "updated_by", length = 36)
    private String updatedBy;

    @Version
    @Column(nullable = false)
    private Long version = 0L;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public SectionEntity() {
    }

    public SectionEntity(String id, String tenantId, String departmentId, String programId, String semesterId, String academicYearId, String code, String name, Integer maxCapacity, Integer currentCapacity, StructureStatus status, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.programId = programId;
        this.semesterId = semesterId;
        this.academicYearId = academicYearId;
        this.code = code;
        this.name = name;
        this.maxCapacity = maxCapacity != null ? maxCapacity : 60;
        this.currentCapacity = currentCapacity != null ? currentCapacity : 0;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.description = description;
        this.isDeleted = isDeleted != null ? isDeleted : false;
        this.deletedAt = deletedAt;
        this.deletedBy = deletedBy;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.version = version != null ? version : 0L;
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

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }

    public Integer getCurrentCapacity() { return currentCapacity; }
    public void setCurrentCapacity(Integer currentCapacity) { this.currentCapacity = currentCapacity; }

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

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public void markDeleted(String userId) {
        this.isDeleted = true;
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = userId;
    }

    public void restore() {
        this.isDeleted = false;
        this.deletedAt = null;
        this.deletedBy = null;
    }

    public static SectionEntityBuilder builder() { return new SectionEntityBuilder(); }

    public static class SectionEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String programId;
        private String semesterId;
        private String academicYearId;
        private String code;
        private String name;
        private Integer maxCapacity = 60;
        private Integer currentCapacity = 0;
        private StructureStatus status = StructureStatus.ACTIVE;
        private String description;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public SectionEntityBuilder id(String id) { this.id = id; return this; }
        public SectionEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public SectionEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public SectionEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public SectionEntityBuilder semesterId(String semesterId) { this.semesterId = semesterId; return this; }
        public SectionEntityBuilder academicYearId(String academicYearId) { this.academicYearId = academicYearId; return this; }
        public SectionEntityBuilder code(String code) { this.code = code; return this; }
        public SectionEntityBuilder name(String name) { this.name = name; return this; }
        public SectionEntityBuilder maxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; return this; }
        public SectionEntityBuilder currentCapacity(Integer currentCapacity) { this.currentCapacity = currentCapacity; return this; }
        public SectionEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public SectionEntityBuilder description(String description) { this.description = description; return this; }
        public SectionEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public SectionEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public SectionEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public SectionEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SectionEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SectionEntityBuilder version(Long version) { this.version = version; return this; }
        public SectionEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SectionEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public SectionEntity build() {
            return new SectionEntity(id, tenantId, departmentId, programId, semesterId, academicYearId, code, name, maxCapacity, currentCapacity, status, description, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
