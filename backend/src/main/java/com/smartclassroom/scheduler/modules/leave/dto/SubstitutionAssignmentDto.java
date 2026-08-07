package com.smartclassroom.scheduler.modules.leave.dto;

import com.smartclassroom.scheduler.modules.leave.enums.SubstitutionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubstitutionAssignmentDto {

    private String id;
    private String leaveRequestId;
    private String timetableEntryId;
    private String originalFacultyId;
    private String substituteFacultyId;
    private LocalDate substitutionDate;
    private SubstitutionStatus status;
    private String notes;
}
