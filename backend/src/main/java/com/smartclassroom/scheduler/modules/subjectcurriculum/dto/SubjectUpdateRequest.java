package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.DifficultyLevel;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class SubjectUpdateRequest {

    @Size(min = 2, max = 255)
    private String name;

    @Size(max = 50)
    private String shortName;

    @Size(max = 1000)
    private String description;

    @Min(1)
    private Integer credits;

    @Min(0)
    private Integer lectureHoursPerWeek;

    @Min(0)
    private Integer tutorialHoursPerWeek;

    @Min(0)
    private Integer practicalHoursPerWeek;

    private SubjectCategory subjectCategory;
    private SubjectType subjectType;
    private DifficultyLevel difficultyLevel;
    private Boolean requiresLaboratory;
    private String equipmentTagsJson;
    private StructureStatus status;

    public SubjectUpdateRequest() {}

    public SubjectUpdateRequest(String name, String shortName, String description, Integer credits, Integer lectureHoursPerWeek, Integer tutorialHoursPerWeek, Integer practicalHoursPerWeek, SubjectCategory subjectCategory, SubjectType subjectType, DifficultyLevel difficultyLevel, Boolean requiresLaboratory, String equipmentTagsJson, StructureStatus status) {
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.credits = credits;
        this.lectureHoursPerWeek = lectureHoursPerWeek;
        this.tutorialHoursPerWeek = tutorialHoursPerWeek;
        this.practicalHoursPerWeek = practicalHoursPerWeek;
        this.subjectCategory = subjectCategory;
        this.subjectType = subjectType;
        this.difficultyLevel = difficultyLevel;
        this.requiresLaboratory = requiresLaboratory;
        this.equipmentTagsJson = equipmentTagsJson;
        this.status = status;
    }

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
