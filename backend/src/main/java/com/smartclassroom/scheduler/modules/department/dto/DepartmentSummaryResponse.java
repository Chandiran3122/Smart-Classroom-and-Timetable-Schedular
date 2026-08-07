package com.smartclassroom.scheduler.modules.department.dto;

import com.smartclassroom.scheduler.modules.department.entity.DepartmentStatus;

public class DepartmentSummaryResponse {
    private String id;
    private String code;
    private String name;
    private String shortName;
    private String schoolName;
    private String hodName;
    private DepartmentStatus status;

    public DepartmentSummaryResponse() {
    }

    public DepartmentSummaryResponse(String id, String code, String name, String shortName, String schoolName, String hodName, DepartmentStatus status) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.schoolName = schoolName;
        this.hodName = hodName;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    public String getHodName() { return hodName; }
    public void setHodName(String hodName) { this.hodName = hodName; }

    public DepartmentStatus getStatus() { return status; }
    public void setStatus(DepartmentStatus status) { this.status = status; }
}
