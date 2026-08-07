package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearResponse;
import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AcademicYearMapper {

    public AcademicYearResponse toDto(AcademicYearEntity entity) {
        if (entity == null) return null;
        return new AcademicYearResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getName(),
                entity.getCode(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getIsCurrent(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }

    public List<AcademicYearResponse> toDtoList(List<AcademicYearEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
