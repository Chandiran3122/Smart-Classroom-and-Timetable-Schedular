package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.AvailabilitySlotType;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomAvailabilityEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomAvailabilityRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomAvailabilityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomAvailabilityServiceImpl implements RoomAvailabilityService {

    private final RoomAvailabilityRepository availabilityRepository;
    private final RoomRepository roomRepository;
    private final RoomAvailabilityMapper availabilityMapper;

    public RoomAvailabilityServiceImpl(RoomAvailabilityRepository availabilityRepository, RoomRepository roomRepository, RoomAvailabilityMapper availabilityMapper) {
        this.availabilityRepository = availabilityRepository;
        this.roomRepository = roomRepository;
        this.availabilityMapper = availabilityMapper;
    }

    @Override
    @Transactional
    public List<RoomAvailabilityResponse> setRoomAvailability(String roomId, String currentUserId, List<RoomAvailabilityRequest> requests) {
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));

        availabilityRepository.deleteByRoomId(roomId);

        List<RoomAvailabilityEntity> entities = new ArrayList<>();
        for (RoomAvailabilityRequest req : requests) {
            RoomAvailabilityEntity entity = RoomAvailabilityEntity.builder()
                    .tenantId(room.getTenantId())
                    .roomId(roomId)
                    .dayOfWeek(req.getDayOfWeek())
                    .startTime(req.getStartTime())
                    .endTime(req.getEndTime())
                    .slotType(req.getSlotType() != null ? req.getSlotType() : AvailabilitySlotType.AVAILABLE)
                    .isRecurring(req.getIsRecurring() != null ? req.getIsRecurring() : true)
                    .remarks(req.getRemarks())
                    .createdBy(currentUserId)
                    .updatedBy(currentUserId)
                    .build();
            entities.add(entity);
        }

        return availabilityMapper.toDtoList(availabilityRepository.saveAll(entities));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomAvailabilityResponse> getRoomAvailability(String roomId) {
        return availabilityMapper.toDtoList(availabilityRepository.findByRoomId(roomId));
    }
}
