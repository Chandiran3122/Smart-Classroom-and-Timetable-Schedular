package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;

public class CurriculumSummary {

    private String id;
    private String code;
    private String name;
    private String academicRegulation;
    private Integer totalCredits;
    private CurriculumStatus status;

    public CurriculumSummary() {}

    public CurriculumSummary(String id, String code, String name, String academicRegulation, Integer totalCredits, CurriculumStatus status) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.academicRegulation = academicRegulation;
        this.totalCredits = totalCredits;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAcademicRegulation() { return academicRegulation; }
    public void setAcademicRegulation(String academicRegulation) { this.academicRegulation = academicRegulation; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public CurriculumStatus getStatus() { return status; }
    public void setStatus(CurriculumStatus status) { this.status = status; }
}
