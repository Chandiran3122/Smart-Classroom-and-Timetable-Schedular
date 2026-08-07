package com.smartclassroom.scheduler.modules.timetable.conflict.detector;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictDetailsDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ConflictCategory;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ConflictSeverityLevel;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class RoomConflictDetector implements ConflictDetector {

    @Override
    public List<ConflictDetailsDto> detect(String timetableId, List<TimetableEntryEntity> entries) {
        List<ConflictDetailsDto> conflicts = new ArrayList<>();
        Map<String, List<TimetableEntryEntity>> map = new HashMap<>();

        for (TimetableEntryEntity e : entries) {
            String roomId = e.getRoomId() != null ? e.getRoomId() : e.getLaboratoryId();
            if (roomId == null) continue;
            String key = roomId + "|" + e.getDayOfWeek() + "|" + e.getTimeSlotId();
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(e);
        }

        for (Map.Entry<String, List<TimetableEntryEntity>> entry : map.entrySet()) {
            if (entry.getValue().size() > 1) {
                List<String> affectedIds = entry.getValue().stream().map(TimetableEntryEntity::getId).toList();
                conflicts.add(ConflictDetailsDto.builder()
                        .conflictId(UUID.randomUUID().toString())
                        .timetableId(timetableId)
                        .category(ConflictCategory.ROOM_DOUBLE_BOOKING)
                        .severity(ConflictSeverityLevel.CRITICAL)
                        .code("HC-003")
                        .description("Room double-booked by multiple classes simultaneously")
                        .affectedEntityIds(affectedIds)
                        .dayOfWeek(entry.getValue().get(0).getDayOfWeek().name())
                        .timeSlotId(entry.getValue().get(0).getTimeSlotId())
                        .suggestedFixes(List.of(RepairActionType.ROOM_REASSIGNMENT, RepairActionType.TIME_SLOT_SWAP))
                        .build());
            }
        }
        return conflicts;
    }
}
