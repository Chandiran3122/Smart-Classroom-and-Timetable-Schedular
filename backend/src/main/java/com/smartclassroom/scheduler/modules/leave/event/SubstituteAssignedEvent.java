package com.smartclassroom.scheduler.modules.leave.event;

import com.smartclassroom.scheduler.modules.leave.dto.SubstitutionAssignmentDto;
import lombok.Getter;

@Getter
public class SubstituteAssignedEvent {
    private final String substitutionId;
    private final SubstitutionAssignmentDto response;

    public SubstituteAssignedEvent(String substitutionId, SubstitutionAssignmentDto response) {
        this.substitutionId = substitutionId;
        this.response = response;
    }
}
