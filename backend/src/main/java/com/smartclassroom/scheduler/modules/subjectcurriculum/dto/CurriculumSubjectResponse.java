package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

public class CurriculumSubjectResponse {

    private String id;
    private String curriculumId;
    private String semesterId;
    private String semesterName;
    private Integer semesterNumber;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private Integer credits;
    private Integer lectureHours;
    private Integer tutorialHours;
    private Integer practicalHours;
    private Boolean isMandatory;
    private EvaluationSchemeDto evaluationScheme;

    public CurriculumSubjectResponse() {}

    public CurriculumSubjectResponse(String id, String curriculumId, String semesterId, String semesterName, Integer semesterNumber, String subjectId, String subjectCode, String subjectName, Integer credits, Integer lectureHours, Integer tutorialHours, Integer practicalHours, Boolean isMandatory, EvaluationSchemeDto evaluationScheme) {
        this.id = id;
        this.curriculumId = curriculumId;
        this.semesterId = semesterId;
        this.semesterName = semesterName;
        this.semesterNumber = semesterNumber;
        this.subjectId = subjectId;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.lectureHours = lectureHours;
        this.tutorialHours = tutorialHours;
        this.practicalHours = practicalHours;
        this.isMandatory = isMandatory;
        this.evaluationScheme = evaluationScheme;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSemesterName() { return semesterName; }
    public void setSemesterName(String semesterName) { this.semesterName = semesterName; }

    public Integer getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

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
