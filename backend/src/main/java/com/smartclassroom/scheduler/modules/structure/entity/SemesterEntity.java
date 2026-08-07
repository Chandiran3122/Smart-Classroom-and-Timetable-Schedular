package com.smartclassroom.scheduler.modules.structure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "semesters")
public class SemesterEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "academic_term_id", nullable = false, length = 36)
    private String academicTermId;

    @Column(name = "semester_number", nullable = false)
    private Integer semesterNumber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer duration = 16; // weeks

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "max_credits", nullable = false)
    private Integer maxCredits = 24;

    @Column(name = "min_credits", nullable = false)
    private Integer minCredits = 12;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StructureStatus status = StructureStatus.ACTIVE;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 1;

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

    public SemesterEntity() {
    }

    public SemesterEntity(String id, String tenantId, String programId, String academicTermId, Integer semesterNumber, String name, Integer duration, LocalDate startDate, LocalDate endDate, Integer maxCredits, Integer minCredits, StructureStatus status, Integer displayOrder, String description, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.programId = programId;
        this.academicTermId = academicTermId;
        this.semesterNumber = semesterNumber;
        this.name = name;
        this.duration = duration != null ? duration : 16;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxCredits = maxCredits != null ? maxCredits : 24;
        this.minCredits = minCredits != null ? minCredits : 12;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.displayOrder = displayOrder != null ? displayOrder : 1;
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

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getAcademicTermId() { return academicTermId; }
    public void setAcademicTermId(String academicTermId) { this.academicTermId = academicTermId; }

    public Integer getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getMaxCredits() { return maxCredits; }
    public void setMaxCredits(Integer maxCredits) { this.maxCredits = maxCredits; }

    public Integer getMinCredits() { return minCredits; }
    public void setMinCredits(Integer minCredits) { this.minCredits = minCredits; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }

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

    public static SemesterEntityBuilder builder() { return new SemesterEntityBuilder(); }

    public static class SemesterEntityBuilder {
        private String id;
        private String tenantId;
        private String programId;
        private String academicTermId;
        private Integer semesterNumber;
        private String name;
        private Integer duration = 16;
        private LocalDate startDate;
        private LocalDate endDate;
        private Integer maxCredits = 24;
        private Integer minCredits = 12;
        private StructureStatus status = StructureStatus.ACTIVE;
        private Integer displayOrder = 1;
        private String description;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public SemesterEntityBuilder id(String id) { this.id = id; return this; }
        public SemesterEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public SemesterEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public SemesterEntityBuilder academicTermId(String academicTermId) { this.academicTermId = academicTermId; return this; }
        public SemesterEntityBuilder semesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; return this; }
        public SemesterEntityBuilder name(String name) { this.name = name; return this; }
        public SemesterEntityBuilder duration(Integer duration) { this.duration = duration; return this; }
        public SemesterEntityBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public SemesterEntityBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public SemesterEntityBuilder maxCredits(Integer maxCredits) { this.maxCredits = maxCredits; return this; }
        public SemesterEntityBuilder minCredits(Integer minCredits) { this.minCredits = minCredits; return this; }
        public SemesterEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public SemesterEntityBuilder displayOrder(Integer displayOrder) { this.displayOrder = displayOrder; return this; }
        public SemesterEntityBuilder description(String description) { this.description = description; return this; }
        public SemesterEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public SemesterEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public SemesterEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public SemesterEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SemesterEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SemesterEntityBuilder version(Long version) { this.version = version; return this; }
        public SemesterEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SemesterEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public SemesterEntity build() {
            return new SemesterEntity(id, tenantId, programId, academicTermId, semesterNumber, name, duration, startDate, endDate, maxCredits, minCredits, status, displayOrder, description, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
