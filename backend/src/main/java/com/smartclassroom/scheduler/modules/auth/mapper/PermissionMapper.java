package com.smartclassroom.scheduler.modules.auth.mapper;

import com.smartclassroom.scheduler.modules.auth.dto.PermissionResponse;
import com.smartclassroom.scheduler.modules.auth.entity.PermissionEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PermissionMapper {

    public PermissionResponse toDto(PermissionEntity entity) {
        if (entity == null) return null;
        return new PermissionResponse(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getModule()
        );
    }

    public List<PermissionResponse> toDtoList(List<PermissionEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
