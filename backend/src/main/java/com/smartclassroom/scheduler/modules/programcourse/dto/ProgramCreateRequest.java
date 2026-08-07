package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.DurationUnit;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ProgramCreateRequest {

    @NotBlank(message = "Department ID is required")
    private String departmentId;

    @NotBlank(message = "Program code is required")
    @Size(min = 2, max = 50, message = "Code must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Z0-9_-]+$", message = "Program code must be uppercase alphanumeric (with optional - or _)")
    private String code;

    @NotBlank(message = "Program name is required")
    @Size(min = 3, max = 255, message = "Name must be between 3 and 255 characters")
    private String name;

    @Size(max = 50, message = "Short name must be at most 50 characters")
    private String shortName;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    @NotNull(message = "Program level is required")
    private ProgramLevel programLevel = ProgramLevel.UG;

    @Min(value = 1, message = "Duration must be at least 1")
    private Integer duration = 4;

    private DurationUnit durationUnit = DurationUnit.YEARS;

    @Min(value = 1, message = "Credits required must be at least 1")
    private Integer creditsRequired = 160;

    private String coordinatorUserId;
    private ProgramCourseStatus status = ProgramCourseStatus.ACTIVE;

    public ProgramCreateRequest() {
    }

    public ProgramCreateRequest(String departmentId, String code, String name, String shortName, String description, ProgramLevel programLevel, Integer duration, DurationUnit durationUnit, Integer creditsRequired, String coordinatorUserId, ProgramCourseStatus status) {
        this.departmentId = departmentId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.programLevel = programLevel != null ? programLevel : ProgramLevel.UG;
        this.duration = duration != null ? duration : 4;
        this.durationUnit = durationUnit != null ? durationUnit : DurationUnit.YEARS;
        this.creditsRequired = creditsRequired != null ? creditsRequired : 160;
        this.coordinatorUserId = coordinatorUserId;
        this.status = status != null ? status : ProgramCourseStatus.ACTIVE;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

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
