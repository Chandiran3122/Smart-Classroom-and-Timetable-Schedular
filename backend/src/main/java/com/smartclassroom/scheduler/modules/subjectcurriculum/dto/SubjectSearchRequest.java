package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;

public class SubjectSearchRequest {

    private String searchTerm;
    private String departmentId;
    private String programId;
    private String semesterId;
    private String academicTermId;
    private SubjectType subjectType;
    private SubjectCategory subjectCategory;
    private Integer credits;
    private StructureStatus status;

    private int page = 0;
    private int size = 20;
    private String sortBy = "code";
    private String sortDirection = "ASC";

    public SubjectSearchRequest() {}

    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getAcademicTermId() { return academicTermId; }
    public void setAcademicTermId(String academicTermId) { this.academicTermId = academicTermId; }

    public SubjectType getSubjectType() { return subjectType; }
    public void setSubjectType(SubjectType subjectType) { this.subjectType = subjectType; }

    public SubjectCategory getSubjectCategory() { return subjectCategory; }
    public void setSubjectCategory(SubjectCategory subjectCategory) { this.subjectCategory = subjectCategory; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getSortDirection() { return sortDirection; }
    public void setSortDirection(String sortDirection) { this.sortDirection = sortDirection; }
}
