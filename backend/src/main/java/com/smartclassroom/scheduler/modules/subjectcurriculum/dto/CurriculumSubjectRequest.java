package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CurriculumSubjectRequest {

    @NotBlank
    private String semesterId;

    @NotBlank
    private String subjectId;

    @NotNull
    @Min(1)
    private Integer semesterNumber;

    @NotNull
    @Min(1)
    private Integer credits;

    @NotNull
    @Min(0)
    private Integer lectureHours;

    @Min(0)
    private Integer tutorialHours = 0;

    @Min(0)
    private Integer practicalHours = 0;

    private Boolean isMandatory = true;

    private EvaluationSchemeDto evaluationScheme;

    public CurriculumSubjectRequest() {}

    public CurriculumSubjectRequest(String semesterId, String subjectId, Integer semesterNumber, Integer credits, Integer lectureHours, Integer tutorialHours, Integer practicalHours, Boolean isMandatory, EvaluationSchemeDto evaluationScheme) {
        this.semesterId = semesterId;
        this.subjectId = subjectId;
        this.semesterNumber = semesterNumber;
        this.credits = credits;
        this.lectureHours = lectureHours;
        this.tutorialHours = tutorialHours != null ? tutorialHours : 0;
        this.practicalHours = practicalHours != null ? practicalHours : 0;
        this.isMandatory = isMandatory != null ? isMandatory : true;
        this.evaluationScheme = evaluationScheme;
    }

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

    public EvaluationSchemeDto getEvaluationScheme() { return evaluationScheme; }
    public void setEvaluationScheme(EvaluationSchemeDto evaluationScheme) { this.evaluationScheme = evaluationScheme; }
}
