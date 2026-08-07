package com.smartclassroom.scheduler.modules.subjectcurriculum.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "curriculums")
public class CurriculumEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "academic_regulation", nullable = false, length = 100)
    private String academicRegulation;

    @Column(name = "academic_year_id", length = 36)
    private String academicYearId;

    @Column(name = "effective_from", nullable = false)
    private LocalDate effectiveFrom;

    @Column(name = "effective_to")
    private LocalDate effectiveTo;

    @Column(name = "total_credits", nullable = false)
    private Integer totalCredits = 160;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CurriculumStatus status = CurriculumStatus.ACTIVE;

    @Column(name = "version_number", nullable = false)
    private Integer versionNumber = 1;

    @Column(length = 1000)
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

    public CurriculumEntity() {}

    public CurriculumEntity(String id, String tenantId, String departmentId, String programId, String code, String name, String academicRegulation, String academicYearId, LocalDate effectiveFrom, LocalDate effectiveTo, Integer totalCredits, CurriculumStatus status, Integer versionNumber, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.programId = programId;
        this.code = code;
        this.name = name;
        this.academicRegulation = academicRegulation;
        this.academicYearId = academicYearId;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.totalCredits = totalCredits != null ? totalCredits : 160;
        this.status = status != null ? status : CurriculumStatus.ACTIVE;
        this.versionNumber = versionNumber != null ? versionNumber : 1;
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

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAcademicRegulation() { return academicRegulation; }
    public void setAcademicRegulation(String academicRegulation) { this.academicRegulation = academicRegulation; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public LocalDate getEffectiveFrom() { return effectiveFrom; }
    public void setEffectiveFrom(LocalDate effectiveFrom) { this.effectiveFrom = effectiveFrom; }

    public LocalDate getEffectiveTo() { return effectiveTo; }
    public void setEffectiveTo(LocalDate effectiveTo) { this.effectiveTo = effectiveTo; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public CurriculumStatus getStatus() { return status; }
    public void setStatus(CurriculumStatus status) { this.status = status; }

    public Integer getVersionNumber() { return versionNumber; }
    public void setVersionNumber(Integer versionNumber) { this.versionNumber = versionNumber; }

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

    public static CurriculumEntityBuilder builder() { return new CurriculumEntityBuilder(); }

    public static class CurriculumEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String programId;
        private String code;
        private String name;
        private String academicRegulation;
        private String academicYearId;
        private LocalDate effectiveFrom;
        private LocalDate effectiveTo;
        private Integer totalCredits = 160;
        private CurriculumStatus status = CurriculumStatus.ACTIVE;
        private Integer versionNumber = 1;
        private String description;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CurriculumEntityBuilder id(String id) { this.id = id; return this; }
        public CurriculumEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public CurriculumEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public CurriculumEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public CurriculumEntityBuilder code(String code) { this.code = code; return this; }
        public CurriculumEntityBuilder name(String name) { this.name = name; return this; }
        public CurriculumEntityBuilder academicRegulation(String academicRegulation) { this.academicRegulation = academicRegulation; return this; }
        public CurriculumEntityBuilder academicYearId(String academicYearId) { this.academicYearId = academicYearId; return this; }
        public CurriculumEntityBuilder effectiveFrom(LocalDate effectiveFrom) { this.effectiveFrom = effectiveFrom; return this; }
        public CurriculumEntityBuilder effectiveTo(LocalDate effectiveTo) { this.effectiveTo = effectiveTo; return this; }
        public CurriculumEntityBuilder totalCredits(Integer totalCredits) { this.totalCredits = totalCredits; return this; }
        public CurriculumEntityBuilder status(CurriculumStatus status) { this.status = status; return this; }
        public CurriculumEntityBuilder versionNumber(Integer versionNumber) { this.versionNumber = versionNumber; return this; }
        public CurriculumEntityBuilder description(String description) { this.description = description; return this; }
        public CurriculumEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public CurriculumEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public CurriculumEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public CurriculumEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public CurriculumEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public CurriculumEntityBuilder version(Long version) { this.version = version; return this; }
        public CurriculumEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CurriculumEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public CurriculumEntity build() {
            return new CurriculumEntity(id, tenantId, departmentId, programId, code, name, academicRegulation, academicYearId, effectiveFrom, effectiveTo, totalCredits, status, versionNumber, description, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
