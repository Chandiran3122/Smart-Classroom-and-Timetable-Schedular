package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.HolidayResponse;
import com.smartclassroom.scheduler.modules.admin.entity.HolidayEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class HolidayMapper {

    public HolidayResponse toDto(HolidayEntity entity) {
        if (entity == null) return null;
        return new HolidayResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getName(),
                entity.getHolidayDate(),
                entity.getHolidayType(),
                entity.getIsRecurring(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }

    public List<HolidayResponse> toDtoList(List<HolidayEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
