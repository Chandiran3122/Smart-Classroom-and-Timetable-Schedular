package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ElectiveGroupRequest {

    @NotBlank
    private String curriculumId;

    @NotBlank
    private String semesterId;

    @NotBlank
    @Size(min = 2, max = 50)
    private String code;

    @NotBlank
    @Size(min = 2, max = 255)
    private String name;

    private ElectiveType electiveType = ElectiveType.PROFESSIONAL_ELECTIVE;

    @NotNull
    @Min(1)
    private Integer minimumSelection = 1;

    @NotNull
    @Min(1)
    private Integer maximumSelection = 1;

    @NotNull
    @Min(1)
    private Integer totalCredits = 3;

    @Size(max = 500)
    private String description;

    private StructureStatus status = StructureStatus.ACTIVE;

    private List<String> subjectIds;

    public ElectiveGroupRequest() {}

    public ElectiveGroupRequest(String curriculumId, String semesterId, String code, String name, ElectiveType electiveType, Integer minimumSelection, Integer maximumSelection, Integer totalCredits, String description, StructureStatus status, List<String> subjectIds) {
        this.curriculumId = curriculumId;
        this.semesterId = semesterId;
        this.code = code;
        this.name = name;
        this.electiveType = electiveType != null ? electiveType : ElectiveType.PROFESSIONAL_ELECTIVE;
        this.minimumSelection = minimumSelection != null ? minimumSelection : 1;
        this.maximumSelection = maximumSelection != null ? maximumSelection : 1;
        this.totalCredits = totalCredits != null ? totalCredits : 3;
        this.description = description;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.subjectIds = subjectIds;
    }

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ElectiveType getElectiveType() { return electiveType; }
    public void setElectiveType(ElectiveType electiveType) { this.electiveType = electiveType; }

    public Integer getMinimumSelection() { return minimumSelection; }
    public void setMinimumSelection(Integer minimumSelection) { this.minimumSelection = minimumSelection; }

    public Integer getMaximumSelection() { return maximumSelection; }
    public void setMaximumSelection(Integer maximumSelection) { this.maximumSelection = maximumSelection; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public List<String> getSubjectIds() { return subjectIds; }
    public void setSubjectIds(List<String> subjectIds) { this.subjectIds = subjectIds; }
}
