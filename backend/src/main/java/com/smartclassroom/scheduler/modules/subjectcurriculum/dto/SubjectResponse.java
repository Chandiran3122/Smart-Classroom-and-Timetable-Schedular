package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.DifficultyLevel;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;

import java.time.LocalDateTime;

public class SubjectResponse {

    private String id;
    private String tenantId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String semesterId;
    private String semesterName;
    private String academicTermId;
    private String academicTermName;
    private String code;
    private String name;
    private String shortName;
    private String description;
    private Integer credits;
    private Integer lectureHoursPerWeek;
    private Integer tutorialHoursPerWeek;
    private Integer practicalHoursPerWeek;
    private Integer totalWeeklyHours;
    private SubjectCategory subjectCategory;
    private SubjectType subjectType;
    private DifficultyLevel difficultyLevel;
    private Boolean requiresLaboratory;
    private String equipmentTagsJson;
    private StructureStatus status;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public SubjectResponse() {}

    public SubjectResponse(String id, String tenantId, String departmentId, String departmentName, String programId, String programName, String semesterId, String semesterName, String academicTermId, String academicTermName, String code, String name, String shortName, String description, Integer credits, Integer lectureHoursPerWeek, Integer tutorialHoursPerWeek, Integer practicalHoursPerWeek, Integer totalWeeklyHours, SubjectCategory subjectCategory, SubjectType subjectType, DifficultyLevel difficultyLevel, Boolean requiresLaboratory, String equipmentTagsJson, StructureStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.programId = programId;
        this.programName = programName;
        this.semesterId = semesterId;
        this.semesterName = semesterName;
        this.academicTermId = academicTermId;
        this.academicTermName = academicTermName;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.credits = credits;
        this.lectureHoursPerWeek = lectureHoursPerWeek;
        this.tutorialHoursPerWeek = tutorialHoursPerWeek;
        this.practicalHoursPerWeek = practicalHoursPerWeek;
        this.totalWeeklyHours = totalWeeklyHours;
        this.subjectCategory = subjectCategory;
        this.subjectType = subjectType;
        this.difficultyLevel = difficultyLevel;
        this.requiresLaboratory = requiresLaboratory;
        this.equipmentTagsJson = equipmentTagsJson;
        this.status = status;
        this.isDeleted = isDeleted;
        this.deletedAt = deletedAt;
        this.deletedBy = deletedBy;
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSemesterName() { return semesterName; }
    public void setSemesterName(String semesterName) { this.semesterName = semesterName; }

    public String getAcademicTermId() { return academicTermId; }
    public void setAcademicTermId(String academicTermId) { this.academicTermId = academicTermId; }

    public String getAcademicTermName() { return academicTermName; }
    public void setAcademicTermName(String academicTermName) { this.academicTermName = academicTermName; }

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

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
