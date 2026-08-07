package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.*;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RoomService {

    RoomResponse createRoom(String tenantId, String currentUserId, RoomCreateRequest request);

    RoomResponse updateRoom(String id, String currentUserId, RoomUpdateRequest request);

    void softDeleteRoom(String id, String currentUserId);

    RoomResponse restoreRoom(String id, String currentUserId);

    RoomResponse updateRoomStatus(String id, String currentUserId, RoomStatus status);

    RoomResponse getRoomById(String id);

    RoomResponse getRoomByCode(String tenantId, String code);

    List<RoomResponse> getAllRooms(String tenantId);

    List<RoomResponse> getRoomsByBuilding(String tenantId, String buildingId);

    List<RoomResponse> getRoomsByType(String tenantId, RoomType roomType);

    Page<RoomResponse> searchRooms(String tenantId, RoomSearchRequest request);

    // AI Scheduling Matrix Exporters (Sections 8 & 21)
    RoomAvailabilityMatrix getRoomAvailabilityMatrix(String roomId);

    RoomConstraintModel getRoomConstraintModel(String roomId);

    RoomCapacityMatrix getRoomCapacityMatrix(String tenantId, String buildingId);
}
