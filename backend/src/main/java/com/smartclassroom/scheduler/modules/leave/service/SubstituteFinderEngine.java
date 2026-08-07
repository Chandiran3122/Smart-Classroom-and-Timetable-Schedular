package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;

import java.time.LocalDate;
import java.util.List;

public interface SubstituteFinderEngine {

    List<SubstituteCandidateDto> findQualifiedSubstitutes(String tenantId, String subjectId, String timeSlotId, LocalDate targetDate, String originalFacultyId);
}
