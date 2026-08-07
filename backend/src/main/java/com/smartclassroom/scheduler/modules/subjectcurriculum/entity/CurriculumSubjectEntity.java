package com.smartclassroom.scheduler.modules.subjectcurriculum.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "curriculum_subjects")
public class CurriculumSubjectEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "curriculum_id", nullable = false, length = 36)
    private String curriculumId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Column(name = "semester_number", nullable = false)
    private Integer semesterNumber;

    @Column(nullable = false)
    private Integer credits;

    @Column(name = "lecture_hours", nullable = false)
    private Integer lectureHours;

    @Column(name = "tutorial_hours", nullable = false)
    private Integer tutorialHours = 0;

    @Column(name = "practical_hours", nullable = false)
    private Integer practicalHours = 0;

    @Column(name = "is_mandatory", nullable = false)
    private Boolean isMandatory = true;

    @Column(name = "evaluation_scheme_json", columnDefinition = "TEXT")
    private String evaluationSchemeJson;

    @Column(name = "created_by", length = 36)
    private String createdBy;

    @Column(name = "updated_by", length = 36)
    private String updatedBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public CurriculumSubjectEntity() {}

    public CurriculumSubjectEntity(String id, String tenantId, String curriculumId, String semesterId, String subjectId, Integer semesterNumber, Integer credits, Integer lectureHours, Integer tutorialHours, Integer practicalHours, Boolean isMandatory, String evaluationSchemeJson, String createdBy, String updatedBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.curriculumId = curriculumId;
        this.semesterId = semesterId;
        this.subjectId = subjectId;
        this.semesterNumber = semesterNumber;
        this.credits = credits;
        this.lectureHours = lectureHours;
        this.tutorialHours = tutorialHours != null ? tutorialHours : 0;
        this.practicalHours = practicalHours != null ? practicalHours : 0;
        this.isMandatory = isMandatory != null ? isMandatory : true;
        this.evaluationSchemeJson = evaluationSchemeJson;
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

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public Integer getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public Integer getLectureHours() { return lectureHours; }
    public void setLectureHours(Integer lectureHours) { this.lectureHours = lectureHours; }

    public Integer getTutorialHours() { return tutorialHours; }
    public void setTutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; }

    public Integer getPracticalHours() { return practicalHours; }
    public void setPracticalHours(Integer practicalHours) { this.practicalHours = practicalHours; }

    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }

    public String getEvaluationSchemeJson() { return evaluationSchemeJson; }
    public void setEvaluationSchemeJson(String evaluationSchemeJson) { this.evaluationSchemeJson = evaluationSchemeJson; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static CurriculumSubjectEntityBuilder builder() { return new CurriculumSubjectEntityBuilder(); }

    public static class CurriculumSubjectEntityBuilder {
        private String id;
        private String tenantId;
        private String curriculumId;
        private String semesterId;
        private String subjectId;
        private Integer semesterNumber;
        private Integer credits;
        private Integer lectureHours;
        private Integer tutorialHours = 0;
        private Integer practicalHours = 0;
        private Boolean isMandatory = true;
        private String evaluationSchemeJson;
        private String createdBy;
        private String updatedBy;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CurriculumSubjectEntityBuilder id(String id) { this.id = id; return this; }
        public CurriculumSubjectEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public CurriculumSubjectEntityBuilder curriculumId(String curriculumId) { this.curriculumId = curriculumId; return this; }
        public CurriculumSubjectEntityBuilder semesterId(String semesterId) { this.semesterId = semesterId; return this; }
        public CurriculumSubjectEntityBuilder subjectId(String subjectId) { this.subjectId = subjectId; return this; }
        public CurriculumSubjectEntityBuilder semesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; return this; }
        public CurriculumSubjectEntityBuilder credits(Integer credits) { this.credits = credits; return this; }
        public CurriculumSubjectEntityBuilder lectureHours(Integer lectureHours) { this.lectureHours = lectureHours; return this; }
        public CurriculumSubjectEntityBuilder tutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; return this; }
        public CurriculumSubjectEntityBuilder practicalHours(Integer practicalHours) { this.practicalHours = practicalHours; return this; }
        public CurriculumSubjectEntityBuilder isMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; return this; }
        public CurriculumSubjectEntityBuilder evaluationSchemeJson(String evaluationSchemeJson) { this.evaluationSchemeJson = evaluationSchemeJson; return this; }
        public CurriculumSubjectEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public CurriculumSubjectEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public CurriculumSubjectEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CurriculumSubjectEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public CurriculumSubjectEntity build() {
            return new CurriculumSubjectEntity(id, tenantId, curriculumId, semesterId, subjectId, semesterNumber, credits, lectureHours, tutorialHours, practicalHours, isMandatory, evaluationSchemeJson, createdBy, updatedBy, createdAt, updatedAt);
        }
    }
}
