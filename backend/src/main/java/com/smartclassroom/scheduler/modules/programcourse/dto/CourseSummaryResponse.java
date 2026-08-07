package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.CourseType;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;

public class CourseSummaryResponse {
    private String id;
    private String code;
    private String name;
    private String shortName;
    private Integer credits;
    private CourseType courseType;
    private String departmentName;
    private String programName;
    private ProgramCourseStatus status;

    public CourseSummaryResponse() {
    }

    public CourseSummaryResponse(String id, String code, String name, String shortName, Integer credits, CourseType courseType, String departmentName, String programName, ProgramCourseStatus status) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.credits = credits;
        this.courseType = courseType;
        this.departmentName = departmentName;
        this.programName = programName;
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

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }
}
