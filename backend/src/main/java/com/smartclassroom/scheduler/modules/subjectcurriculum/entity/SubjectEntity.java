package com.smartclassroom.scheduler.modules.subjectcurriculum.entity;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "subjects")
public class SubjectEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", length = 36)
    private String programId;

    @Column(name = "semester_id", length = 36)
    private String semesterId;

    @Column(name = "academic_term_id", length = 36)
    private String academicTermId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "short_name", length = 50)
    private String shortName;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer credits = 3;

    @Column(name = "lecture_hours_per_week", nullable = false)
    private Integer lectureHoursPerWeek = 3;

    @Column(name = "tutorial_hours_per_week", nullable = false)
    private Integer tutorialHoursPerWeek = 0;

    @Column(name = "practical_hours_per_week", nullable = false)
    private Integer practicalHoursPerWeek = 0;

    @Column(name = "total_weekly_hours", nullable = false)
    private Integer totalWeeklyHours = 3;

    @Enumerated(EnumType.STRING)
    @Column(name = "subject_category", nullable = false, length = 50)
    private SubjectCategory subjectCategory = SubjectCategory.CORE;

    @Enumerated(EnumType.STRING)
    @Column(name = "subject_type", nullable = false, length = 50)
    private SubjectType subjectType = SubjectType.THEORY;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false, length = 30)
    private DifficultyLevel difficultyLevel = DifficultyLevel.INTERMEDIATE;

    @Column(name = "requires_laboratory", nullable = false)
    private Boolean requiresLaboratory = false;

    @Column(name = "equipment_tags_json", length = 500)
    private String equipmentTagsJson;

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

    public SubjectEntity() {}

    public SubjectEntity(String id, String tenantId, String departmentId, String programId, String semesterId, String academicTermId, String code, String name, String shortName, String description, Integer credits, Integer lectureHoursPerWeek, Integer tutorialHoursPerWeek, Integer practicalHoursPerWeek, Integer totalWeeklyHours, SubjectCategory subjectCategory, SubjectType subjectType, DifficultyLevel difficultyLevel, Boolean requiresLaboratory, String equipmentTagsJson, StructureStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.programId = programId;
        this.semesterId = semesterId;
        this.academicTermId = academicTermId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.credits = credits != null ? credits : 3;
        this.lectureHoursPerWeek = lectureHoursPerWeek != null ? lectureHoursPerWeek : 3;
        this.tutorialHoursPerWeek = tutorialHoursPerWeek != null ? tutorialHoursPerWeek : 0;
        this.practicalHoursPerWeek = practicalHoursPerWeek != null ? practicalHoursPerWeek : 0;
        this.totalWeeklyHours = totalWeeklyHours != null ? totalWeeklyHours : (this.lectureHoursPerWeek + this.tutorialHoursPerWeek + this.practicalHoursPerWeek);
        this.subjectCategory = subjectCategory != null ? subjectCategory : SubjectCategory.CORE;
        this.subjectType = subjectType != null ? subjectType : SubjectType.THEORY;
        this.difficultyLevel = difficultyLevel != null ? difficultyLevel : DifficultyLevel.INTERMEDIATE;
        this.requiresLaboratory = requiresLaboratory != null ? requiresLaboratory : false;
        this.equipmentTagsJson = equipmentTagsJson;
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
        if (totalWeeklyHours == null || totalWeeklyHours == 0) {
            totalWeeklyHours = (lectureHoursPerWeek != null ? lectureHoursPerWeek : 0) +
                               (tutorialHoursPerWeek != null ? tutorialHoursPerWeek : 0) +
                               (practicalHoursPerWeek != null ? practicalHoursPerWeek : 0);
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        totalWeeklyHours = (lectureHoursPerWeek != null ? lectureHoursPerWeek : 0) +
                           (tutorialHoursPerWeek != null ? tutorialHoursPerWeek : 0) +
                           (practicalHoursPerWeek != null ? practicalHoursPerWeek : 0);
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

    public String getAcademicTermId() { return academicTermId; }
    public void setAcademicTermId(String academicTermId) { this.academicTermId = academicTermId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public Integer getLectureHoursPerWeek() { return lectureHoursPerWeek; }
    public void setLectureHoursPerWeek(Integer lectureHoursPerWeek) { this.lectureHoursPerWeek = lectureHoursPerWeek; }

    public Integer getTutorialHoursPerWeek() { return tutorialHoursPerWeek; }
    public void setTutorialHoursPerWeek(Integer tutorialHoursPerWeek) { this.tutorialHoursPerWeek = tutorialHoursPerWeek; }

    public Integer getPracticalHoursPerWeek() { return practicalHoursPerWeek; }
    public void setPracticalHoursPerWeek(Integer practicalHoursPerWeek) { this.practicalHoursPerWeek = practicalHoursPerWeek; }

    public Integer getTotalWeeklyHours() { return totalWeeklyHours; }
    public void setTotalWeeklyHours(Integer totalWeeklyHours) { this.totalWeeklyHours = totalWeeklyHours; }

    public SubjectCategory getSubjectCategory() { return subjectCategory; }
    public void setSubjectCategory(SubjectCategory subjectCategory) { this.subjectCategory = subjectCategory; }

    public SubjectType getSubjectType() { return subjectType; }
    public void setSubjectType(SubjectType subjectType) { this.subjectType = subjectType; }

    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    public Boolean getRequiresLaboratory() { return requiresLaboratory; }
    public void setRequiresLaboratory(Boolean requiresLaboratory) { this.requiresLaboratory = requiresLaboratory; }

    public String getEquipmentTagsJson() { return equipmentTagsJson; }
    public void setEquipmentTagsJson(String equipmentTagsJson) { this.equipmentTagsJson = equipmentTagsJson; }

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

    public static SubjectEntityBuilder builder() { return new SubjectEntityBuilder(); }

    public static class SubjectEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String programId;
        private String semesterId;
        private String academicTermId;
        private String code;
        private String name;
        private String shortName;
        private String description;
        private Integer credits = 3;
        private Integer lectureHoursPerWeek = 3;
        private Integer tutorialHoursPerWeek = 0;
        private Integer practicalHoursPerWeek = 0;
        private Integer totalWeeklyHours = 3;
        private SubjectCategory subjectCategory = SubjectCategory.CORE;
        private SubjectType subjectType = SubjectType.THEORY;
        private DifficultyLevel difficultyLevel = DifficultyLevel.INTERMEDIATE;
        private Boolean requiresLaboratory = false;
        private String equipmentTagsJson;
        private StructureStatus status = StructureStatus.ACTIVE;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public SubjectEntityBuilder id(String id) { this.id = id; return this; }
        public SubjectEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public SubjectEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public SubjectEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public SubjectEntityBuilder semesterId(String semesterId) { this.semesterId = semesterId; return this; }
        public SubjectEntityBuilder academicTermId(String academicTermId) { this.academicTermId = academicTermId; return this; }
        public SubjectEntityBuilder code(String code) { this.code = code; return this; }
        public SubjectEntityBuilder name(String name) { this.name = name; return this; }
        public SubjectEntityBuilder shortName(String shortName) { this.shortName = shortName; return this; }
        public SubjectEntityBuilder description(String description) { this.description = description; return this; }
        public SubjectEntityBuilder credits(Integer credits) { this.credits = credits; return this; }
        public SubjectEntityBuilder lectureHoursPerWeek(Integer lectureHoursPerWeek) { this.lectureHoursPerWeek = lectureHoursPerWeek; return this; }
        public SubjectEntityBuilder tutorialHoursPerWeek(Integer tutorialHoursPerWeek) { this.tutorialHoursPerWeek = tutorialHoursPerWeek; return this; }
        public SubjectEntityBuilder practicalHoursPerWeek(Integer practicalHoursPerWeek) { this.practicalHoursPerWeek = practicalHoursPerWeek; return this; }
        public SubjectEntityBuilder totalWeeklyHours(Integer totalWeeklyHours) { this.totalWeeklyHours = totalWeeklyHours; return this; }
        public SubjectEntityBuilder subjectCategory(SubjectCategory subjectCategory) { this.subjectCategory = subjectCategory; return this; }
        public SubjectEntityBuilder subjectType(SubjectType subjectType) { this.subjectType = subjectType; return this; }
        public SubjectEntityBuilder difficultyLevel(DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; return this; }
        public SubjectEntityBuilder requiresLaboratory(Boolean requiresLaboratory) { this.requiresLaboratory = requiresLaboratory; return this; }
        public SubjectEntityBuilder equipmentTagsJson(String equipmentTagsJson) { this.equipmentTagsJson = equipmentTagsJson; return this; }
        public SubjectEntityBuilder status(StructureStatus status) { this.status = status; return this; }
        public SubjectEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public SubjectEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public SubjectEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public SubjectEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SubjectEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SubjectEntityBuilder version(Long version) { this.version = version; return this; }
        public SubjectEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SubjectEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public SubjectEntity build() {
            return new SubjectEntity(id, tenantId, departmentId, programId, semesterId, academicTermId, code, name, shortName, description, credits, lectureHoursPerWeek, tutorialHoursPerWeek, practicalHoursPerWeek, totalWeeklyHours, subjectCategory, subjectType, difficultyLevel, requiresLaboratory, equipmentTagsJson, status, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
