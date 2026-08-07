package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomConstraintModel {

    private String roomId;
    private String roomCode;
    private RoomType roomType;
    private int capacity;
    private boolean isAirConditioned;
    private boolean isSmartClassroom;
    private boolean isProjectorAvailable;
}
