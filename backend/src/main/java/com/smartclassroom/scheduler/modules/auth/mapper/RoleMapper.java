package com.smartclassroom.scheduler.modules.auth.mapper;

import com.smartclassroom.scheduler.modules.auth.dto.RoleResponse;
import com.smartclassroom.scheduler.modules.auth.entity.RoleEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RoleMapper {

    private final PermissionMapper permissionMapper;

    public RoleMapper(PermissionMapper permissionMapper) {
        this.permissionMapper = permissionMapper;
    }

    public RoleResponse toDto(RoleEntity entity) {
        if (entity == null) return null;
        return new RoleResponse(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPermissions() != null ? 
                        entity.getPermissions().stream().map(permissionMapper::toDto).collect(Collectors.toList()) : List.of()
        );
    }

    public List<RoleResponse> toDtoList(List<RoleEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
