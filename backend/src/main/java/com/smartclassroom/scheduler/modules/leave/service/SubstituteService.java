package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;
import com.smartclassroom.scheduler.modules.leave.dto.SubstitutionAssignmentDto;

import java.time.LocalDate;
import java.util.List;

public interface SubstituteService {

    List<SubstituteCandidateDto> getEligibleSubstitutes(String tenantId, String subjectId, String timeSlotId, LocalDate targetDate, String originalFacultyId);

    SubstitutionAssignmentDto assignSubstitute(String tenantId, String userId, SubstitutionAssignmentDto assignment);
}
