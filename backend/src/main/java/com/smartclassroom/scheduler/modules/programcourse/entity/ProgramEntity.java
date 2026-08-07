package com.smartclassroom.scheduler.modules.programcourse.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "programs")
public class ProgramEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "short_name", length = 50)
    private String shortName;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "program_level", nullable = false, length = 50)
    private ProgramLevel programLevel = ProgramLevel.UG;

    @Column(nullable = false)
    private Integer duration = 4;

    @Enumerated(EnumType.STRING)
    @Column(name = "duration_unit", nullable = false, length = 20)
    private DurationUnit durationUnit = DurationUnit.YEARS;

    @Column(name = "credits_required", nullable = false)
    private Integer creditsRequired = 160;

    @Column(name = "coordinator_user_id", length = 36)
    private String coordinatorUserId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ProgramCourseStatus status = ProgramCourseStatus.ACTIVE;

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

    public ProgramEntity() {
    }

    public ProgramEntity(String id, String tenantId, String departmentId, String code, String name, String shortName, String description, ProgramLevel programLevel, Integer duration, DurationUnit durationUnit, Integer creditsRequired, String coordinatorUserId, ProgramCourseStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.programLevel = programLevel != null ? programLevel : ProgramLevel.UG;
        this.duration = duration != null ? duration : 4;
        this.durationUnit = durationUnit != null ? durationUnit : DurationUnit.YEARS;
        this.creditsRequired = creditsRequired != null ? creditsRequired : 160;
        this.coordinatorUserId = coordinatorUserId;
        this.status = status != null ? status : ProgramCourseStatus.ACTIVE;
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

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProgramLevel getProgramLevel() { return programLevel; }
    public void setProgramLevel(ProgramLevel programLevel) { this.programLevel = programLevel; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public DurationUnit getDurationUnit() { return durationUnit; }
    public void setDurationUnit(DurationUnit durationUnit) { this.durationUnit = durationUnit; }

    public Integer getCreditsRequired() { return creditsRequired; }
    public void setCreditsRequired(Integer creditsRequired) { this.creditsRequired = creditsRequired; }

    public String getCoordinatorUserId() { return coordinatorUserId; }
    public void setCoordinatorUserId(String coordinatorUserId) { this.coordinatorUserId = coordinatorUserId; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }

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

    public static ProgramEntityBuilder builder() {
        return new ProgramEntityBuilder();
    }

    public static class ProgramEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String code;
        private String name;
        private String shortName;
        private String description;
        private ProgramLevel programLevel = ProgramLevel.UG;
        private Integer duration = 4;
        private DurationUnit durationUnit = DurationUnit.YEARS;
        private Integer creditsRequired = 160;
        private String coordinatorUserId;
        private ProgramCourseStatus status = ProgramCourseStatus.ACTIVE;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ProgramEntityBuilder id(String id) { this.id = id; return this; }
        public ProgramEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public ProgramEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public ProgramEntityBuilder code(String code) { this.code = code; return this; }
        public ProgramEntityBuilder name(String name) { this.name = name; return this; }
        public ProgramEntityBuilder shortName(String shortName) { this.shortName = shortName; return this; }
        public ProgramEntityBuilder description(String description) { this.description = description; return this; }
        public ProgramEntityBuilder programLevel(ProgramLevel programLevel) { this.programLevel = programLevel; return this; }
        public ProgramEntityBuilder duration(Integer duration) { this.duration = duration; return this; }
        public ProgramEntityBuilder durationUnit(DurationUnit durationUnit) { this.durationUnit = durationUnit; return this; }
        public ProgramEntityBuilder creditsRequired(Integer creditsRequired) { this.creditsRequired = creditsRequired; return this; }
        public ProgramEntityBuilder coordinatorUserId(String coordinatorUserId) { this.coordinatorUserId = coordinatorUserId; return this; }
        public ProgramEntityBuilder status(ProgramCourseStatus status) { this.status = status; return this; }
        public ProgramEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public ProgramEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public ProgramEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public ProgramEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ProgramEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ProgramEntityBuilder version(Long version) { this.version = version; return this; }
        public ProgramEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ProgramEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public ProgramEntity build() {
            return new ProgramEntity(id, tenantId, departmentId, code, name, shortName, description, programLevel, duration, durationUnit, creditsRequired, coordinatorUserId, status, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
