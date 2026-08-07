package com.smartclassroom.scheduler.modules.subjectcurriculum.entity;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "elective_groups")
public class ElectiveGroupEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "curriculum_id", nullable = false, length = 36)
    private String curriculumId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "elective_type", nullable = false, length = 50)
    private ElectiveType electiveType = ElectiveType.PROFESSIONAL_ELECTIVE;

    @Column(name = "minimum_selection", nullable = false)
    private Integer minimumSelection = 1;

    @Column(name = "maximum_selection", nullable = false)
    private Integer maximumSelection = 1;

    @Column(name = "total_credits", nullable = false)
    private Integer totalCredits = 3;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StructureStatus status = StructureStatus.ACTIVE;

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

    public ElectiveGroupEntity() {}

    public ElectiveGroupEntity(String id, String tenantId, String curriculumId, String semesterId, String code, String name, ElectiveType electiveType, Integer minimumSelection, Integer maximumSelection, Integer totalCredits, String description, StructureStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.curriculumId = curriculumId;
        this.semesterId = semesterId;
        this.code = code;
        this.name = name;
        this.electiveType = electiveType != null ? electiveType : ElectiveType.PROFESSIONAL_ELECTIVE;
        this.minimumSelection = minimumSelection != null ? minimumSelection : 1;
        this.maximumSelection = maximumSelection != null ? maximumSelection : 1;
        this.totalCredits = totalCredits != null ? totalCredits : 3;
        this.description = description;
        this.status = status != null ? status : StructureStatus.ACTIVE;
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

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ElectiveType getElectiveType() { return electiveType; }
    public void setElectiveType(ElectiveType electiveType) { this.electiveType = electiveType; }

    public Integer getMinimumSelection() { return minimumSelection; }
    public void setMinimumSelection(Integer minimumSelection) { this.minimumSelection = minimumSelection; }

    public Integer getMaximumSelection() { return maximumSelection; }
    public void setMaximumSelection(Integer maximumSelection) { this.maximumSelection = maximumSelection; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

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

    public static ElectiveGroupEntityBuilder builder() { return new ElectiveGroupEntityBuilder(); }

    public static class ElectiveGroupEntityBuilder {
        private String id;
        private String tenantId;
        private String curriculumId;
        private String semesterId;
        private String code;
        private String name;
        private ElectiveType electiveType = ElectiveType.PROFESSIONAL_ELECTIVE;
        private Integer minimumSelection = 1;
        private Integer maximumSelection = 1;
        private Integer totalCredits = 3;
        private String description;
        private StructureStatus status = StructureStatus.ACTIVE;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ElectiveGroupEntityBuilder id(String id) { this.id = id; return this; }
        public ElectiveGroupEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public ElectiveGroupEntityBuilder curriculumId(String curriculumId) { this.curriculumId = curriculumId; return this; }
        public ElectiveGroupEntityBuilder semesterId(String semesterId) { this.semesterId = semesterId; return this; }
        public ElectiveGroupEntityBuilder code(String code) { this.code = code; return this; }
        public ElectiveGroupEntityBuilder name(String name) { this.name = name; return this; }
        public ElectiveGroupEntityBuilder electiveType(ElectiveType electiveType) { this.electiveType = electiveType; return this; }
        public ElectiveGroupEntityBuilder minimumSelection(Integer minimumSelection) { this.minimumSelection = minimumSelection; return this; }
        public ElectiveGroupEntityBuilder maximumSelection(Integer maximumSelection) { this.maximumSelection = maximumSelection; return this; }
        public ElectiveGroupEntityBuilder totalCredits(Integer totalCredits) { this.totalCredits = totalCredits; return this; }
        public ElectiveGroupEntityBuilder description(String description) { this.description = description; return this; }
        public ElectiveGroupEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public ElectiveGroupEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public ElectiveGroupEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public ElectiveGroupEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public ElectiveGroupEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ElectiveGroupEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ElectiveGroupEntityBuilder version(Long version) { this.version = version; return this; }
        public ElectiveGroupEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ElectiveGroupEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public ElectiveGroupEntity build() {
            return new ElectiveGroupEntity(id, tenantId, curriculumId, semesterId, code, name, electiveType, minimumSelection, maximumSelection, totalCredits, description, status, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
