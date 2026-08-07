package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a room is double-booked for two different classes at the same slot. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomConflict {
    private String roomId;
    private String roomCode;
    private String dayOfWeek;
    private String timeSlotId;
    private String entryIdA;
    private String entryIdB;
    private String description;
    private int penaltyScore;
}
