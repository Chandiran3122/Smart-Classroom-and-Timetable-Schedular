package com.smartclassroom.scheduler.modules.structure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_terms")
public class AcademicTermEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "academic_year_id", nullable = false, length = 36)
    private String academicYearId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "term_type", nullable = false, length = 50)
    private TermType termType = TermType.ODD;

    @Column(name = "is_current", nullable = false)
    private Boolean isCurrent = false;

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

    public AcademicTermEntity() {
    }

    public AcademicTermEntity(String id, String tenantId, String academicYearId, String code, String name, LocalDate startDate, LocalDate endDate, TermType termType, Boolean isCurrent, StructureStatus status, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.academicYearId = academicYearId;
        this.code = code;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.termType = termType != null ? termType : TermType.ODD;
        this.isCurrent = isCurrent != null ? isCurrent : false;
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

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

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

    public static AcademicTermEntityBuilder builder() { return new AcademicTermEntityBuilder(); }

    public static class AcademicTermEntityBuilder {
        private String id;
        private String tenantId;
        private String academicYearId;
        private String code;
        private String name;
        private LocalDate startDate;
        private LocalDate endDate;
        private TermType termType = TermType.ODD;
        private Boolean isCurrent = false;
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

        public AcademicTermEntityBuilder id(String id) { this.id = id; return this; }
        public AcademicTermEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public AcademicTermEntityBuilder academicYearId(String academicYearId) { this.academicYearId = academicYearId; return this; }
        public AcademicTermEntityBuilder code(String code) { this.code = code; return this; }
        public AcademicTermEntityBuilder name(String name) { this.name = name; return this; }
        public AcademicTermEntityBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public AcademicTermEntityBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public AcademicTermEntityBuilder termType(TermType termType) { this.termType = termType; return this; }
        public AcademicTermEntityBuilder isCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; return this; }
        public AcademicTermEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public AcademicTermEntityBuilder description(String description) { this.description = description; return this; }
        public AcademicTermEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public AcademicTermEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public AcademicTermEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public AcademicTermEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public AcademicTermEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public AcademicTermEntityBuilder version(Long version) { this.version = version; return this; }
        public AcademicTermEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public AcademicTermEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public AcademicTermEntity build() {
            return new AcademicTermEntity(id, tenantId, academicYearId, code, name, startDate, endDate, termType, isCurrent, status, description, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
