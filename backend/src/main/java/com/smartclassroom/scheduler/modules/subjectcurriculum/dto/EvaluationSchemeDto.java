package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class EvaluationSchemeDto {

    @NotNull
    @Min(0) @Max(100)
    private Integer internalAssessment = 20;

    @NotNull
    @Min(0) @Max(100)
    private Integer assignment = 10;

    @NotNull
    @Min(0) @Max(100)
    private Integer quiz = 10;

    @NotNull
    @Min(0) @Max(100)
    private Integer labPractical = 0;

    @NotNull
    @Min(0) @Max(100)
    private Integer project = 0;

    @NotNull
    @Min(0) @Max(100)
    private Integer seminar = 0;

    @NotNull
    @Min(0) @Max(100)
    private Integer endSemesterExam = 60;

    @NotNull
    @Min(0) @Max(100)
    private Integer passingMarks = 40;

    public EvaluationSchemeDto() {}

    public EvaluationSchemeDto(Integer internalAssessment, Integer assignment, Integer quiz, Integer labPractical, Integer project, Integer seminar, Integer endSemesterExam, Integer passingMarks) {
        this.internalAssessment = internalAssessment != null ? internalAssessment : 20;
        this.assignment = assignment != null ? assignment : 10;
        this.quiz = quiz != null ? quiz : 10;
        this.labPractical = labPractical != null ? labPractical : 0;
        this.project = project != null ? project : 0;
        this.seminar = seminar != null ? seminar : 0;
        this.endSemesterExam = endSemesterExam != null ? endSemesterExam : 60;
        this.passingMarks = passingMarks != null ? passingMarks : 40;
    }

    public Integer getInternalAssessment() { return internalAssessment; }
    public void setInternalAssessment(Integer internalAssessment) { this.internalAssessment = internalAssessment; }

    public Integer getAssignment() { return assignment; }
    public void setAssignment(Integer assignment) { this.assignment = assignment; }

    public Integer getQuiz() { return quiz; }
    public void setQuiz(Integer quiz) { this.quiz = quiz; }

    public Integer getLabPractical() { return labPractical; }
    public void setLabPractical(Integer labPractical) { this.labPractical = labPractical; }

    public Integer getProject() { return project; }
    public void setProject(Integer project) { this.project = project; }

    public Integer getSeminar() { return seminar; }
    public void setSeminar(Integer seminar) { this.seminar = seminar; }

    public Integer getEndSemesterExam() { return endSemesterExam; }
    public void setEndSemesterExam(Integer endSemesterExam) { this.endSemesterExam = endSemesterExam; }

    public Integer getPassingMarks() { return passingMarks; }
    public void setPassingMarks(Integer passingMarks) { this.passingMarks = passingMarks; }

    public int getTotalWeightage() {
        return (internalAssessment != null ? internalAssessment : 0) +
               (assignment != null ? assignment : 0) +
               (quiz != null ? quiz : 0) +
               (labPractical != null ? labPractical : 0) +
               (project != null ? project : 0) +
               (seminar != null ? seminar : 0) +
               (endSemesterExam != null ? endSemesterExam : 0);
    }
}
