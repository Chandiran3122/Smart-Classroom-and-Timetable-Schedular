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
public class RoomReassignmentRepairStrategy implements ConflictRepairStrategy {

    private final TimetableEntryRepository entryRepository;

    public RoomReassignmentRepairStrategy(TimetableEntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Override
    public RepairActionType getActionType() {
        return RepairActionType.ROOM_REASSIGNMENT;
    }

    @Override
    public RepairResponseDto repair(RepairRequestDto request) {
        if (request.getTargetEntryId() == null || request.getReplacementRoomId() == null) {
            return RepairResponseDto.builder()
                    .timetableId(request.getTimetableId())
                    .isSuccess(false)
                    .actionTaken(getActionType())
                    .message("Target entry ID and replacement room ID must be provided")
                    .build();
        }

        TimetableEntryEntity entry = entryRepository.findById(request.getTargetEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTargetEntryId()));

        entry.setRoomId(request.getReplacementRoomId());
        entryRepository.save(entry);

        return RepairResponseDto.builder()
                .timetableId(request.getTimetableId())
                .isSuccess(true)
                .conflictsResolved(1)
                .actionTaken(getActionType())
                .modifiedEntryIds(List.of(entry.getId()))
                .message("Room reassigned successfully to room: " + request.getReplacementRoomId())
                .build();
    }
}
