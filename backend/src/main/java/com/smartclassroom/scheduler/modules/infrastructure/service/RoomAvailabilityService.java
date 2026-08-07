package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityResponse;

import java.util.List;

public interface RoomAvailabilityService {

    List<RoomAvailabilityResponse> setRoomAvailability(String roomId, String currentUserId, List<RoomAvailabilityRequest> requests);

    List<RoomAvailabilityResponse> getRoomAvailability(String roomId);
}
