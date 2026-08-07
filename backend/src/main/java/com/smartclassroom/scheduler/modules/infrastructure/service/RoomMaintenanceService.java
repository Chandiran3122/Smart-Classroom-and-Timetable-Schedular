package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceResponse;

import java.util.List;

public interface RoomMaintenanceService {

    RoomMaintenanceResponse scheduleMaintenance(String roomId, String currentUserId, RoomMaintenanceRequest request);

    RoomMaintenanceResponse updateMaintenance(String id, String currentUserId, RoomMaintenanceRequest request);

    List<RoomMaintenanceResponse> getMaintenanceByRoom(String roomId);
}
