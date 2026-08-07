package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.DurationUnit;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class ProgramUpdateRequest {

    private String departmentId;

    @Size(min = 3, max = 255, message = "Name must be between 3 and 255 characters")
    private String name;

    @Size(max = 50, message = "Short name must be at most 50 characters")
    private String shortName;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    private ProgramLevel programLevel;

    @Min(value = 1, message = "Duration must be at least 1")
    private Integer duration;

    private DurationUnit durationUnit;

    @Min(value = 1, message = "Credits required must be at least 1")
    private Integer creditsRequired;

    private String coordinatorUserId;
    private ProgramCourseStatus status;

    public ProgramUpdateRequest() {
    }

    public ProgramUpdateRequest(String departmentId, String name, String shortName, String description, ProgramLevel programLevel, Integer duration, DurationUnit durationUnit, Integer creditsRequired, String coordinatorUserId, ProgramCourseStatus status) {
        this.departmentId = departmentId;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.programLevel = programLevel;
        this.duration = duration;
        this.durationUnit = durationUnit;
        this.creditsRequired = creditsRequired;
        this.coordinatorUserId = coordinatorUserId;
        this.status = status;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProgramLevel getProgramLevel() { return programLevel; }
    public void setProgramLevel(ProgramLevel programLevel) { this.programLevel = programLevel; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public DurationUnit getDurationUnit() { return durationUnit; }
    public void setDurationUnit(DurationUnit durationUnit) { this.durationUnit = durationUnit; }

    public Integer getCreditsRequired() { return creditsRequired; }
    public void setCreditsRequired(Integer creditsRequired) { this.creditsRequired = creditsRequired; }

    public String getCoordinatorUserId() { return coordinatorUserId; }
    public void setCoordinatorUserId(String coordinatorUserId) { this.coordinatorUserId = coordinatorUserId; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }
}
