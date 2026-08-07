package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomMaintenanceEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RoomMaintenanceMapper {

    private final RoomRepository roomRepository;

    public RoomMaintenanceMapper(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public RoomMaintenanceResponse toDto(RoomMaintenanceEntity entity) {
        if (entity == null) return null;
        return new RoomMaintenanceResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getRoomId(),
                roomRepository.findById(entity.getRoomId()).map(r -> r.getRoomCode()).orElse("Unknown Room"),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getMaintenanceStatus(),
                entity.getPriority(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<RoomMaintenanceResponse> toDtoList(List<RoomMaintenanceEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
