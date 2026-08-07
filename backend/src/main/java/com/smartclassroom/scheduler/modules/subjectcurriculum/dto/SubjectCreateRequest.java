package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.DifficultyLevel;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SubjectCreateRequest {

    @NotBlank
    private String departmentId;

    private String programId;
    private String semesterId;
    private String academicTermId;

    @NotBlank
    @Size(min = 2, max = 50)
    private String code;

    @NotBlank
    @Size(min = 2, max = 255)
    private String name;

    @Size(max = 50)
    private String shortName;

    @Size(max = 1000)
    private String description;

    @NotNull
    @Min(1)
    private Integer credits = 3;

    @NotNull
    @Min(0)
    private Integer lectureHoursPerWeek = 3;

    @NotNull
    @Min(0)
    private Integer tutorialHoursPerWeek = 0;

    @NotNull
    @Min(0)
    private Integer practicalHoursPerWeek = 0;

    private SubjectCategory subjectCategory = SubjectCategory.CORE;
    private SubjectType subjectType = SubjectType.THEORY;
    private DifficultyLevel difficultyLevel = DifficultyLevel.INTERMEDIATE;

    private Boolean requiresLaboratory = false;
    private String equipmentTagsJson;
    private StructureStatus status = StructureStatus.ACTIVE;

    public SubjectCreateRequest() {}

    public SubjectCreateRequest(String departmentId, String programId, String semesterId, String academicTermId, String code, String name, String shortName, String description, Integer credits, Integer lectureHoursPerWeek, Integer tutorialHoursPerWeek, Integer practicalHoursPerWeek, SubjectCategory subjectCategory, SubjectType subjectType, DifficultyLevel difficultyLevel, Boolean requiresLaboratory, String equipmentTagsJson, StructureStatus status) {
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
        this.subjectCategory = subjectCategory != null ? subjectCategory : SubjectCategory.CORE;
        this.subjectType = subjectType != null ? subjectType : SubjectType.THEORY;
        this.difficultyLevel = difficultyLevel != null ? difficultyLevel : DifficultyLevel.INTERMEDIATE;
        this.requiresLaboratory = requiresLaboratory != null ? requiresLaboratory : false;
        this.equipmentTagsJson = equipmentTagsJson;
        this.status = status != null ? status : StructureStatus.ACTIVE;
    }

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
}
