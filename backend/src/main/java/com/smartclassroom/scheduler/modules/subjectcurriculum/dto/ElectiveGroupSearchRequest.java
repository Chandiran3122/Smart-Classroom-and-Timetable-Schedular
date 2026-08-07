package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveType;

public class ElectiveGroupSearchRequest {

    private String searchTerm;
    private String curriculumId;
    private String semesterId;
    private ElectiveType electiveType;
    private StructureStatus status;

    private int page = 0;
    private int size = 20;
    private String sortBy = "code";
    private String sortDirection = "ASC";

    public ElectiveGroupSearchRequest() {}

    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public ElectiveType getElectiveType() { return electiveType; }
    public void setElectiveType(ElectiveType electiveType) { this.electiveType = electiveType; }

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
