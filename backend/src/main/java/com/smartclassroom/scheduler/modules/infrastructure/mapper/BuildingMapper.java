package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.BuildingEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BuildingMapper {

    public BuildingResponse toDto(BuildingEntity entity) {
        if (entity == null) return null;
        return new BuildingResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getBuildingCode(),
                entity.getBuildingName(),
                entity.getCampus(),
                entity.getAddress(),
                entity.getNumberOfFloors(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<BuildingResponse> toDtoList(List<BuildingEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
