package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;

public class AcademicTermSearchRequest {

    private String academicYearId;
    private String name;
    private String code;
    private TermType termType;
    private StructureStatus status;
    private Boolean includeDeleted = false;

    private int page = 0;
    private int size = 20;
    private String sortBy = "startDate";
    private String sortDirection = "DESC";

    public AcademicTermSearchRequest() {
    }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public TermType getTermType() { return termType; }
    public void setTermType(TermType termType) { this.termType = termType; }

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
