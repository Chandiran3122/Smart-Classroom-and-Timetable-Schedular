package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigResponse;
import com.smartclassroom.scheduler.modules.admin.entity.WorkingDayConfigEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WorkingDayMapper {

    public WorkingDayConfigResponse toDto(WorkingDayConfigEntity entity) {
        if (entity == null) return null;
        return new WorkingDayConfigResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDayOfWeek(),
                entity.getIsWorkingDay(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getLunchStartTime(),
                entity.getLunchEndTime()
        );
    }

    public List<WorkingDayConfigResponse> toDtoList(List<WorkingDayConfigEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
