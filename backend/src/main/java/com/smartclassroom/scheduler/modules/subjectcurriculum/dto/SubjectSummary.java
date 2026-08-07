package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;

public class SubjectSummary {

    private String id;
    private String code;
    private String name;
    private Integer credits;
    private SubjectType subjectType;
    private SubjectCategory subjectCategory;

    public SubjectSummary() {}

    public SubjectSummary(String id, String code, String name, Integer credits, SubjectType subjectType, SubjectCategory subjectCategory) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.subjectType = subjectType;
        this.subjectCategory = subjectCategory;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public SubjectType getSubjectType() { return subjectType; }
    public void setSubjectType(SubjectType subjectType) { this.subjectType = subjectType; }

    public SubjectCategory getSubjectCategory() { return subjectCategory; }
    public void setSubjectCategory(SubjectCategory subjectCategory) { this.subjectCategory = subjectCategory; }
}
