package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class SemesterCreateRequest {

    @NotBlank(message = "Program ID is required")
    private String programId;

    @NotBlank(message = "Academic term ID is required")
    private String academicTermId;

    @NotNull(message = "Semester number is required")
    @Min(value = 1, message = "Semester number must be at least 1")
    private Integer semesterNumber;

    @NotBlank(message = "Semester name is required")
    private String name;

    @Min(value = 1, message = "Duration in weeks must be at least 1")
    private Integer duration = 16;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @Min(value = 1, message = "Maximum credits must be at least 1")
    private Integer maxCredits = 24;

    @Min(value = 1, message = "Minimum credits must be at least 1")
    private Integer minCredits = 12;

    private StructureStatus status = StructureStatus.ACTIVE;
    private Integer displayOrder = 1;
    private String description;

    public SemesterCreateRequest() {
    }

    public SemesterCreateRequest(String programId, String academicTermId, Integer semesterNumber, String name, Integer duration, LocalDate startDate, LocalDate endDate, Integer maxCredits, Integer minCredits, StructureStatus status, Integer displayOrder, String description) {
        this.programId = programId;
        this.academicTermId = academicTermId;
        this.semesterNumber = semesterNumber;
        this.name = name;
        this.duration = duration != null ? duration : 16;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxCredits = maxCredits != null ? maxCredits : 24;
        this.minCredits = minCredits != null ? minCredits : 12;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.displayOrder = displayOrder != null ? displayOrder : 1;
        this.description = description;
    }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getAcademicTermId() { return academicTermId; }
    public void setAcademicTermId(String academicTermId) { this.academicTermId = academicTermId; }

    public Integer getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(Integer semesterNumber) { this.semesterNumber = semesterNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getMaxCredits() { return maxCredits; }
    public void setMaxCredits(Integer maxCredits) { this.maxCredits = maxCredits; }

    public Integer getMinCredits() { return minCredits; }
    public void setMinCredits(Integer minCredits) { this.minCredits = minCredits; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
