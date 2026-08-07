package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.CourseType;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class CourseUpdateRequest {

    private String departmentId;
    private String programId;

    @Size(min = 3, max = 255, message = "Title must be between 3 and 255 characters")
    private String name;

    @Size(max = 50, message = "Short name must be at most 50 characters")
    private String shortName;

    @Min(value = 1, message = "Credits must be at least 1")
    private Integer credits;

    private CourseType courseType;

    @Min(value = 0, message = "Theory hours cannot be negative")
    private Integer theoryHours;

    @Min(value = 0, message = "Practical hours cannot be negative")
    private Integer practicalHours;

    @Min(value = 0, message = "Tutorial hours cannot be negative")
    private Integer tutorialHours;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    private ProgramCourseStatus status;

    public CourseUpdateRequest() {
    }

    public CourseUpdateRequest(String departmentId, String programId, String name, String shortName, Integer credits, CourseType courseType, Integer theoryHours, Integer practicalHours, Integer tutorialHours, String description, ProgramCourseStatus status) {
        this.departmentId = departmentId;
        this.programId = programId;
        this.name = name;
        this.shortName = shortName;
        this.credits = credits;
        this.courseType = courseType;
        this.theoryHours = theoryHours;
        this.practicalHours = practicalHours;
        this.tutorialHours = tutorialHours;
        this.description = description;
        this.status = status;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }

    public Integer getTheoryHours() { return theoryHours; }
    public void setTheoryHours(Integer theoryHours) { this.theoryHours = theoryHours; }

    public Integer getPracticalHours() { return practicalHours; }
    public void setPracticalHours(Integer practicalHours) { this.practicalHours = practicalHours; }

    public Integer getTutorialHours() { return tutorialHours; }
    public void setTutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }
}
