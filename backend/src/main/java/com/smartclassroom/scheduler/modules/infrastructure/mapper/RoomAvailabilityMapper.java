package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomAvailabilityEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RoomAvailabilityMapper {

    private final RoomRepository roomRepository;

    public RoomAvailabilityMapper(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public RoomAvailabilityResponse toDto(RoomAvailabilityEntity entity) {
        if (entity == null) return null;
        return new RoomAvailabilityResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getRoomId(),
                roomRepository.findById(entity.getRoomId()).map(r -> r.getRoomCode()).orElse("Unknown Room"),
                entity.getDayOfWeek(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getSlotType(),
                entity.getIsRecurring(),
                entity.getRemarks(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<RoomAvailabilityResponse> toDtoList(List<RoomAvailabilityEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
