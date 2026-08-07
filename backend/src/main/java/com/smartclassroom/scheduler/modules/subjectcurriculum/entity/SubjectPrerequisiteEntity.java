package com.smartclassroom.scheduler.modules.subjectcurriculum.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "subject_prerequisites")
public class SubjectPrerequisiteEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Column(name = "prerequisite_subject_id", nullable = false, length = 36)
    private String prerequisiteSubjectId;

    @Enumerated(EnumType.STRING)
    @Column(name = "prerequisite_type", nullable = false, length = 30)
    private PrerequisiteType prerequisiteType = PrerequisiteType.PREREQUISITE;

    @Column(name = "minimum_grade", length = 10)
    private String minimumGrade = "D";

    @Column(name = "is_mandatory", nullable = false)
    private Boolean isMandatory = true;

    @Column(length = 500)
    private String description;

    @Column(name = "created_by", length = 36)
    private String createdBy;

    @Column(name = "updated_by", length = 36)
    private String updatedBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public SubjectPrerequisiteEntity() {}

    public SubjectPrerequisiteEntity(String id, String tenantId, String subjectId, String prerequisiteSubjectId, PrerequisiteType prerequisiteType, String minimumGrade, Boolean isMandatory, String description, String createdBy, String updatedBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.subjectId = subjectId;
        this.prerequisiteSubjectId = prerequisiteSubjectId;
        this.prerequisiteType = prerequisiteType != null ? prerequisiteType : PrerequisiteType.PREREQUISITE;
        this.minimumGrade = minimumGrade != null ? minimumGrade : "D";
        this.isMandatory = isMandatory != null ? isMandatory : true;
        this.description = description;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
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

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public String getPrerequisiteSubjectId() { return prerequisiteSubjectId; }
    public void setPrerequisiteSubjectId(String prerequisiteSubjectId) { this.prerequisiteSubjectId = prerequisiteSubjectId; }

    public PrerequisiteType getPrerequisiteType() { return prerequisiteType; }
    public void setPrerequisiteType(PrerequisiteType prerequisiteType) { this.prerequisiteType = prerequisiteType; }

    public String getMinimumGrade() { return minimumGrade; }
    public void setMinimumGrade(String minimumGrade) { this.minimumGrade = minimumGrade; }

    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static SubjectPrerequisiteEntityBuilder builder() { return new SubjectPrerequisiteEntityBuilder(); }

    public static class SubjectPrerequisiteEntityBuilder {
        private String id;
        private String tenantId;
        private String subjectId;
        private String prerequisiteSubjectId;
        private PrerequisiteType prerequisiteType = PrerequisiteType.PREREQUISITE;
        private String minimumGrade = "D";
        private Boolean isMandatory = true;
        private String description;
        private String createdBy;
        private String updatedBy;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public SubjectPrerequisiteEntityBuilder id(String id) { this.id = id; return this; }
        public SubjectPrerequisiteEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public SubjectPrerequisiteEntityBuilder subjectId(String subjectId) { this.subjectId = subjectId; return this; }
        public SubjectPrerequisiteEntityBuilder prerequisiteSubjectId(String prerequisiteSubjectId) { this.prerequisiteSubjectId = prerequisiteSubjectId; return this; }
        public SubjectPrerequisiteEntityBuilder prerequisiteType(PrerequisiteType prerequisiteType) { this.prerequisiteType = prerequisiteType; return this; }
        public SubjectPrerequisiteEntityBuilder minimumGrade(String minimumGrade) { this.minimumGrade = minimumGrade; return this; }
        public SubjectPrerequisiteEntityBuilder isMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; return this; }
        public SubjectPrerequisiteEntityBuilder description(String description) { this.description = description; return this; }
        public SubjectPrerequisiteEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SubjectPrerequisiteEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SubjectPrerequisiteEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SubjectPrerequisiteEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public SubjectPrerequisiteEntity build() {
            return new SubjectPrerequisiteEntity(id, tenantId, subjectId, prerequisiteSubjectId, prerequisiteType, minimumGrade, isMandatory, description, createdBy, updatedBy, createdAt, updatedAt);
        }
    }
}
