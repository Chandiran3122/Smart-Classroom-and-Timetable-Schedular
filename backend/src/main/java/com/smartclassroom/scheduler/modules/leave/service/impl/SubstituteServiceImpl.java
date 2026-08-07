package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;
import com.smartclassroom.scheduler.modules.leave.dto.SubstitutionAssignmentDto;
import com.smartclassroom.scheduler.modules.leave.service.FacultySubstitutionService;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubstituteServiceImpl implements SubstituteService {

    private final SubstituteFinderEngine finderEngine;
    private final FacultySubstitutionService assignmentService;

    public SubstituteServiceImpl(SubstituteFinderEngine finderEngine, FacultySubstitutionService assignmentService) {
        this.finderEngine = finderEngine;
        this.assignmentService = assignmentService;
    }

    @Override
    public List<SubstituteCandidateDto> getEligibleSubstitutes(String tenantId, String subjectId, String timeSlotId, LocalDate targetDate, String originalFacultyId) {
        return finderEngine.findQualifiedSubstitutes(tenantId, subjectId, timeSlotId, targetDate, originalFacultyId);
    }

    @Override
    public SubstitutionAssignmentDto assignSubstitute(String tenantId, String userId, SubstitutionAssignmentDto assignment) {
        return assignmentService.assignSubstitute(tenantId, userId, assignment);
    }
}
