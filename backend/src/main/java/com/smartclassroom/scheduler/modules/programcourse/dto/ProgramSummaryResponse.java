package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;

public class ProgramSummaryResponse {
    private String id;
    private String code;
    private String name;
    private String shortName;
    private String departmentName;
    private ProgramLevel programLevel;
    private ProgramCourseStatus status;

    public ProgramSummaryResponse() {
    }

    public ProgramSummaryResponse(String id, String code, String name, String shortName, String departmentName, ProgramLevel programLevel, ProgramCourseStatus status) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.departmentName = departmentName;
        this.programLevel = programLevel;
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

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public ProgramLevel getProgramLevel() { return programLevel; }
    public void setProgramLevel(ProgramLevel programLevel) { this.programLevel = programLevel; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }
}
