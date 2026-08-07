package com.smartclassroom.scheduler.modules.programcourse.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "courses")
public class CourseEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", length = 36)
    private String programId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(name = "title", nullable = false)
    private String name;

    @Column(name = "short_name", length = 50)
    private String shortName;

    @Column(nullable = false)
    private Integer credits = 3;

    @Enumerated(EnumType.STRING)
    @Column(name = "course_type", nullable = false, length = 50)
    private CourseType courseType = CourseType.CORE;

    @Column(name = "theory_hours", nullable = false)
    private Integer theoryHours = 3;

    @Column(name = "practical_hours", nullable = false)
    private Integer practicalHours = 0;

    @Column(name = "tutorial_hours", nullable = false)
    private Integer tutorialHours = 0;

    @Column(length = 500)
    private String description;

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

    public CourseEntity() {
    }

    public CourseEntity(String id, String tenantId, String departmentId, String programId, String code, String name, String shortName, Integer credits, CourseType courseType, Integer theoryHours, Integer practicalHours, Integer tutorialHours, String description, ProgramCourseStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.programId = programId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.credits = credits != null ? credits : 3;
        this.courseType = courseType != null ? courseType : CourseType.CORE;
        this.theoryHours = theoryHours != null ? theoryHours : 3;
        this.practicalHours = practicalHours != null ? practicalHours : 0;
        this.tutorialHours = tutorialHours != null ? tutorialHours : 0;
        this.description = description;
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

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }

    public Integer getTheoryHours() { return theoryHours; }
    public void setTheoryHours(Integer theoryHours) { this.theoryHours = theoryHours; }

    public Integer getPracticalHours() { return practicalHours; }
    public void setPracticalHours(Integer practicalHours) { this.practicalHours = practicalHours; }

    public Integer getTutorialHours() { return tutorialHours; }
    public void setTutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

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

    public static CourseEntityBuilder builder() {
        return new CourseEntityBuilder();
    }

    public static class CourseEntityBuilder {
        private String id;
        private String tenantId;
        private String departmentId;
        private String programId;
        private String code;
        private String name;
        private String shortName;
        private Integer credits = 3;
        private CourseType courseType = CourseType.CORE;
        private Integer theoryHours = 3;
        private Integer practicalHours = 0;
        private Integer tutorialHours = 0;
        private String description;
        private ProgramCourseStatus status = ProgramCourseStatus.ACTIVE;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CourseEntityBuilder id(String id) { this.id = id; return this; }
        public CourseEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public CourseEntityBuilder departmentId(String departmentId) { this.departmentId = departmentId; return this; }
        public CourseEntityBuilder programId(String programId) { this.programId = programId; return this; }
        public CourseEntityBuilder code(String code) { this.code = code; return this; }
        public CourseEntityBuilder name(String name) { this.name = name; return this; }
        public CourseEntityBuilder shortName(String shortName) { this.shortName = shortName; return this; }
        public CourseEntityBuilder credits(Integer credits) { this.credits = credits; return this; }
        public CourseEntityBuilder courseType(CourseType courseType) { this.courseType = courseType; return this; }
        public CourseEntityBuilder theoryHours(Integer theoryHours) { this.theoryHours = theoryHours; return this; }
        public CourseEntityBuilder practicalHours(Integer practicalHours) { this.practicalHours = practicalHours; return this; }
        public CourseEntityBuilder tutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; return this; }
        public CourseEntityBuilder description(String description) { this.description = description; return this; }
        public CourseEntityBuilder status(ProgramCourseStatus status) { this.status = status; return this; }
        public CourseEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public CourseEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public CourseEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public CourseEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public CourseEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public CourseEntityBuilder version(Long version) { this.version = version; return this; }
        public CourseEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CourseEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public CourseEntity build() {
            return new CourseEntity(id, tenantId, departmentId, programId, code, name, shortName, credits, courseType, theoryHours, practicalHours, tutorialHours, description, status, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
