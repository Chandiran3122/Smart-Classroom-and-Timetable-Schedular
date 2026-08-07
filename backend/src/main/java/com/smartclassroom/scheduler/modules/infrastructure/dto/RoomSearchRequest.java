package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomSearchRequest {

    private String buildingId;
    private String departmentId;
    private RoomType roomType;
    private Integer minCapacity;
    private RoomStatus currentStatus;
    private Boolean isAirConditioned;
    private Boolean isSmartClassroom;
    private Boolean isProjectorAvailable;
    private String searchTerm;
    private int page = 0;
    private int size = 10;
    private String sortBy = "roomCode";
    private String sortDirection = "ASC";
}
