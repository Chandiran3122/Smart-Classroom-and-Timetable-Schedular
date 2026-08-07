package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingResponse;
import com.smartclassroom.scheduler.modules.admin.entity.SystemSettingEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SystemSettingMapper {

    public SystemSettingResponse toDto(SystemSettingEntity entity) {
        if (entity == null) return null;
        return new SystemSettingResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getSettingKey(),
                entity.getSettingValue(),
                entity.getDescription(),
                entity.getUpdatedAt()
        );
    }

    public List<SystemSettingResponse> toDtoList(List<SystemSettingEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
