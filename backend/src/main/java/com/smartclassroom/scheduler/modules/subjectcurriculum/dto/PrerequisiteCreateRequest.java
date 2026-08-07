package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.PrerequisiteType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PrerequisiteCreateRequest {

    @NotBlank
    private String subjectId;

    @NotBlank
    private String prerequisiteSubjectId;

    private PrerequisiteType prerequisiteType = PrerequisiteType.PREREQUISITE;

    @Size(max = 10)
    private String minimumGrade = "D";

    private Boolean isMandatory = true;

    @Size(max = 500)
    private String description;

    public PrerequisiteCreateRequest() {}

    public PrerequisiteCreateRequest(String subjectId, String prerequisiteSubjectId, PrerequisiteType prerequisiteType, String minimumGrade, Boolean isMandatory, String description) {
        this.subjectId = subjectId;
        this.prerequisiteSubjectId = prerequisiteSubjectId;
        this.prerequisiteType = prerequisiteType != null ? prerequisiteType : PrerequisiteType.PREREQUISITE;
        this.minimumGrade = minimumGrade != null ? minimumGrade : "D";
        this.isMandatory = isMandatory != null ? isMandatory : true;
        this.description = description;
    }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public String getPrerequisiteSubjectId() { return prerequisiteSubjectId; }
    public void setPrerequisiteSubjectId(String prerequisiteSubjectId) { this.prerequisiteSubjectId = prerequisiteSubjectId; }

    public PrerequisiteType getPrerequisiteType() { return prerequisiteType; }
    public void setPrerequisiteType(PrerequisiteType prerequisiteType) { this.prerequisiteType = prerequisiteType; }

    public String getMinimumGrade() { return minimumGrade; }
    public void setMinimumGrade(String minimumGrade) { this.minimumGrade = minimumGrade; }

    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
