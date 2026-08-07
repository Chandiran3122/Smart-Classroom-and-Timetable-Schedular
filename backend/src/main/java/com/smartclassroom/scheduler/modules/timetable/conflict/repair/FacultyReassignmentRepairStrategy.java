package com.smartclassroom.scheduler.modules.timetable.conflict.repair;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairRequestDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FacultyReassignmentRepairStrategy implements ConflictRepairStrategy {

    private final TimetableEntryRepository entryRepository;

    public FacultyReassignmentRepairStrategy(TimetableEntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public RepairActionType getActionType() {
        return RepairActionType.FACULTY_REASSIGNMENT;
    }

    @Override
    public RepairResponseDto repair(RepairRequestDto request) {
        if (request.getTargetEntryId() == null || request.getReplacementFacultyId() == null) {
            return RepairResponseDto.builder()
                    .timetableId(request.getTimetableId())
                    .isSuccess(false)
                    .actionTaken(getActionType())
                    .message("Target entry ID and replacement faculty ID must be provided")
                    .build();
        }

        TimetableEntryEntity entry = entryRepository.findById(request.getTargetEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTargetEntryId()));

        entry.setFacultyId(request.getReplacementFacultyId());
        entryRepository.save(entry);

        return RepairResponseDto.builder()
                .timetableId(request.getTimetableId())
                .isSuccess(true)
                .conflictsResolved(1)
                .actionTaken(getActionType())
                .modifiedEntryIds(List.of(entry.getId()))
                .message("Faculty reassigned successfully to faculty: " + request.getReplacementFacultyId())
                .build();
    }
}
