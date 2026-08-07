package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;

public class ProgramSearchRequest {

    private String departmentId;
    private String name;
    private String code;
    private ProgramLevel programLevel;
    private ProgramCourseStatus status;
    private String coordinatorUserId;
    private Boolean includeDeleted = false;

    private int page = 0;
    private int size = 20;
    private String sortBy = "createdAt";
    private String sortDirection = "DESC";

    public ProgramSearchRequest() {
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public ProgramLevel getProgramLevel() { return programLevel; }
    public void setProgramLevel(ProgramLevel programLevel) { this.programLevel = programLevel; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }

    public String getCoordinatorUserId() { return coordinatorUserId; }
    public void setCoordinatorUserId(String coordinatorUserId) { this.coordinatorUserId = coordinatorUserId; }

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
