package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;

public class CurriculumSearchRequest {

    private String searchTerm;
    private String departmentId;
    private String programId;
    private String academicYearId;
    private CurriculumStatus status;

    private int page = 0;
    private int size = 20;
    private String sortBy = "code";
    private String sortDirection = "ASC";

    public CurriculumSearchRequest() {}

    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public CurriculumStatus getStatus() { return status; }
    public void setStatus(CurriculumStatus status) { this.status = status; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getSortDirection() { return sortDirection; }
    public void setSortDirection(String sortDirection) { this.sortDirection = sortDirection; }
}
