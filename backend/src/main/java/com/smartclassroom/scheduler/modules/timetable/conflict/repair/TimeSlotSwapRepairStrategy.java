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
public class TimeSlotSwapRepairStrategy implements ConflictRepairStrategy {

    private final TimetableEntryRepository entryRepository;

    public TimeSlotSwapRepairStrategy(TimetableEntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public RepairActionType getActionType() {
        return RepairActionType.TIME_SLOT_SWAP;
    }

    @Override
    public RepairResponseDto repair(RepairRequestDto request) {
        if (request.getTargetEntryId() == null || request.getReplacementSlotId() == null) {
            return RepairResponseDto.builder()
                    .timetableId(request.getTimetableId())
                    .isSuccess(false)
                    .actionTaken(getActionType())
                    .message("Target entry ID and replacement time slot ID must be provided")
                    .build();
        }

        TimetableEntryEntity entry = entryRepository.findById(request.getTargetEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTargetEntryId()));

        entry.setTimeSlotId(request.getReplacementSlotId());
        entryRepository.save(entry);

        return RepairResponseDto.builder()
                .timetableId(request.getTimetableId())
                .isSuccess(true)
                .conflictsResolved(1)
                .actionTaken(getActionType())
                .modifiedEntryIds(List.of(entry.getId()))
                .message("Time slot swapped successfully to slot: " + request.getReplacementSlotId())
                .build();
    }
}
