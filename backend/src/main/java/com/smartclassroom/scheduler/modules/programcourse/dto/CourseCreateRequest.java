package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.CourseType;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CourseCreateRequest {

    @NotBlank(message = "Department ID is required")
    private String departmentId;

    private String programId;

    @NotBlank(message = "Course code is required")
    @Size(min = 2, max = 50, message = "Code must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Z0-9_-]+$", message = "Course code must be uppercase alphanumeric (with optional - or _)")
    private String code;

    @NotBlank(message = "Course title is required")
    @Size(min = 3, max = 255, message = "Title must be between 3 and 255 characters")
    private String name;

    @Size(max = 50, message = "Short name must be at most 50 characters")
    private String shortName;

    @NotNull(message = "Credits are required")
    @Min(value = 1, message = "Credits must be at least 1")
    private Integer credits = 3;

    @NotNull(message = "Course type is required")
    private CourseType courseType = CourseType.CORE;

    @Min(value = 0, message = "Theory hours cannot be negative")
    private Integer theoryHours = 3;

    @Min(value = 0, message = "Practical hours cannot be negative")
    private Integer practicalHours = 0;

    @Min(value = 0, message = "Tutorial hours cannot be negative")
    private Integer tutorialHours = 0;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    private ProgramCourseStatus status = ProgramCourseStatus.ACTIVE;

    public CourseCreateRequest() {
    }

    public CourseCreateRequest(String departmentId, String programId, String code, String name, String shortName, Integer credits, CourseType courseType, Integer theoryHours, Integer practicalHours, Integer tutorialHours, String description, ProgramCourseStatus status) {
        this.departmentId = departmentId;
        this.programId = programId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.credits = credits != null ? credits : 3;
        this.courseType = courseType != null ? courseType : CourseType.CORE;
        this.theoryHours = theoryHours != null ? theoryHours : 3;
        this.practicalHours = practicalHours != null ? practicalHours : 0;
        this.tutorialHours = tutorialHours != null ? tutorialHours : 0;
        this.description = description;
        this.status = status != null ? status : ProgramCourseStatus.ACTIVE;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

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
