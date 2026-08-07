package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;
import com.smartclassroom.scheduler.modules.leave.dto.SubstitutionAssignmentDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultySubstitutionEntity;
import com.smartclassroom.scheduler.modules.leave.enums.SubstitutionStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultySubstitutionRepository;
import com.smartclassroom.scheduler.modules.leave.service.FacultySubstitutionService;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FacultySubstitutionServiceImpl implements FacultySubstitutionService {

    private final FacultySubstitutionRepository substitutionRepository;
    private final TimetableEntryRepository entryRepository;
    private final SubstituteFinderEngine substituteFinderEngine;
    private final org.springframework.context.ApplicationEventPublisher eventPublisher;

    public FacultySubstitutionServiceImpl(FacultySubstitutionRepository substitutionRepository,
                                          TimetableEntryRepository entryRepository,
                                          SubstituteFinderEngine substituteFinderEngine,
                                          org.springframework.context.ApplicationEventPublisher eventPublisher) {
        this.substitutionRepository = substitutionRepository;
        this.entryRepository = entryRepository;
        this.substituteFinderEngine = substituteFinderEngine;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public SubstitutionAssignmentDto assignSubstitute(String tenantId, String userId, SubstitutionAssignmentDto dto) {
        // Fetch timetable entry to get details
        TimetableEntryEntity entry = entryRepository.findById(dto.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + dto.getTimetableEntryId()));

        // Validate substitute eligibility and availability
        List<SubstituteCandidateDto> candidates = substituteFinderEngine.findQualifiedSubstitutes(
                tenantId, entry.getSubjectId(), entry.getTimeSlotId(), dto.getSubstitutionDate(), entry.getFacultyId()
        );

        boolean isEligible = candidates.stream()
                .anyMatch(c -> c.getFacultyId().equals(dto.getSubstituteFacultyId()));

        if (!isEligible) {
            throw new IllegalArgumentException("Selected faculty member is not eligible or available for this substitution slot.");
        }

        FacultySubstitutionEntity entity = FacultySubstitutionEntity.builder()
                .tenantId(tenantId)
                .leaveRequestId(dto.getLeaveRequestId())
                .timetableEntryId(dto.getTimetableEntryId())
                .originalFacultyId(entry.getFacultyId()) // ensure matches the timetable entry
                .substituteFacultyId(dto.getSubstituteFacultyId())
                .substitutionDate(dto.getSubstitutionDate())
                .status(dto.getStatus() != null ? dto.getStatus() : SubstitutionStatus.CONFIRMED)
                .notes(dto.getNotes())
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        FacultySubstitutionEntity saved = substitutionRepository.save(entity);
        SubstitutionAssignmentDto result = mapToDto(saved);
        eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.SubstituteAssignedEvent(saved.getId(), result));
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubstitutionAssignmentDto> getSubstitutionsForLeave(String leaveRequestId) {
        return substitutionRepository.findByLeaveRequestId(leaveRequestId).stream().map(this::mapToDto).toList();
    }

    private SubstitutionAssignmentDto mapToDto(FacultySubstitutionEntity entity) {
        return SubstitutionAssignmentDto.builder()
                .id(entity.getId())
                .leaveRequestId(entity.getLeaveRequestId())
                .timetableEntryId(entity.getTimetableEntryId())
                .originalFacultyId(entity.getOriginalFacultyId())
                .substituteFacultyId(entity.getSubstituteFacultyId())
                .substitutionDate(entity.getSubstitutionDate())
                .status(entity.getStatus())
                .notes(entity.getNotes())
                .build();
    }
}
