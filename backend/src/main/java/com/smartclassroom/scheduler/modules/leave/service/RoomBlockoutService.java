package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutResponseDto;

import java.util.List;

public interface RoomBlockoutService {

    RoomBlockoutResponseDto createBlockout(String tenantId, String userId, RoomBlockoutRequestDto request);

    List<RoomBlockoutResponseDto> getActiveBlockouts(String tenantId);

    void cancelBlockout(String blockoutId);

    List<com.smartclassroom.scheduler.modules.infrastructure.dto.RoomResponse> suggestAlternativeRooms(String tenantId, String roomId, java.time.LocalDate date, String timeSlotId);
}
