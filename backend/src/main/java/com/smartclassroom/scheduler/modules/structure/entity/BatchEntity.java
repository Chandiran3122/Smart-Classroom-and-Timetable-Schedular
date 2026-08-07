package com.smartclassroom.scheduler.modules.structure.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "batches")
public class BatchEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "semester_id", length = 36)
    private String semesterId;

    @Column(name = "section_id", length = 36)
    private String sectionId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "admission_year", nullable = false)
    private Integer admissionYear;

    @Column(name = "graduation_year", nullable = false)
    private Integer graduationYear;

    @Column(name = "current_strength", nullable = false)
    private Integer currentStrength = 0;

    @Column(name = "max_strength", nullable = false)
    private Integer maxStrength = 60;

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

    public BatchEntity() {
    }

    public BatchEntity(String id, String tenantId, String departmentId, String programId, String semesterId, String sectionId, String code, String name, Integer admissionYear, Integer graduationYear, Integer currentStrength, Integer maxStrength, StructureStatus status, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.programId = programId;
        this.semesterId = semesterId;
        this.sectionId = sectionId;
        this.code = code;
        this.name = name;
        this.admissionYear = admissionYear;
        this.graduationYear = graduationYear;
        this.currentStrength = currentStrength != null ? currentStrength : 0;
        this.maxStrength = maxStrength != null ? maxStrength : 60;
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

    public static BatchEntityBuilder builder() { return new BatchEntityBuilder(); }

    public static class BatchEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String programId;
        private String semesterId;
        private String sectionId;
        private String code;
        private String name;
        private Integer admissionYear;
        private Integer graduationYear;
        private Integer currentStrength = 0;
        private Integer maxStrength = 60;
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

        public BatchEntityBuilder id(String id) { this.id = id; return this; }
        public BatchEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public BatchEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public BatchEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public BatchEntityBuilder semesterId(String semesterId) { this.semesterId = semesterId; return this; }
        public BatchEntityBuilder sectionId(String sectionId) { this.sectionId = sectionId; return this; }
        public BatchEntityBuilder code(String code) { this.code = code; return this; }
        public BatchEntityBuilder name(String name) { this.name = name; return this; }
        public BatchEntityBuilder admissionYear(Integer admissionYear) { this.admissionYear = admissionYear; return this; }
        public BatchEntityBuilder graduationYear(Integer graduationYear) { this.graduationYear = graduationYear; return this; }
        public BatchEntityBuilder currentStrength(Integer currentStrength) { this.currentStrength = currentStrength; return this; }
        public BatchEntityBuilder maxStrength(Integer maxStrength) { this.maxStrength = maxStrength; return this; }
        public BatchEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public BatchEntityBuilder description(String description) { this.description = description; return this; }
        public BatchEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public BatchEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public BatchEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public BatchEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public BatchEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public BatchEntityBuilder version(Long version) { this.version = version; return this; }
        public BatchEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BatchEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public BatchEntity build() {
            return new BatchEntity(id, tenantId, departmentId, programId, semesterId, sectionId, code, name, admissionYear, graduationYear, currentStrength, maxStrength, status, description, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
