package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EquipmentMapper {

    private final RoomRepository roomRepository;

    public EquipmentMapper(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public EquipmentResponse toDto(EquipmentEntity entity) {
        if (entity == null) return null;
        return new EquipmentResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getAssetNumber(),
                entity.getSerialNumber(),
                entity.getName(),
                entity.getCategory(),
                entity.getPurchaseDate(),
                entity.getWarrantyExpiryDate(),
                entity.getLastMaintenanceDate(),
                entity.getAssignedRoomId(),
                entity.getAssignedRoomId() != null ? roomRepository.findById(entity.getAssignedRoomId()).map(r -> r.getRoomCode()).orElse("Unassigned") : null,
                entity.getEquipmentStatus(),
                entity.getRemarks(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<EquipmentResponse> toDtoList(List<EquipmentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
