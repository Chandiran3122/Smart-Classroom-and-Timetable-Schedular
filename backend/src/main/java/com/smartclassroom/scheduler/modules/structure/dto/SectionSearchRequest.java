package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;

public class SectionSearchRequest {

    private String departmentId;
    private String programId;
    private String semesterId;
    private String code;
    private StructureStatus status;
    private Boolean includeDeleted = false;

    private int page = 0;
    private int size = 20;
    private String sortBy = "code";
    private String sortDirection = "ASC";

    public SectionSearchRequest() {
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public Boolean getIncludeDeleted() { return includeDeleted; }
    public void setIncludeDeleted(Boolean includeDeleted) { this.includeDeleted = includeDeleted; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getSortDirection() { return sortDirection; }
    public void setSortDirection(String sortDirection) { this.sortDirection = sortDirection; }
}
