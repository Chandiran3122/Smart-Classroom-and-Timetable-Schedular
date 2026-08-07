package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyAvailabilityEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AvailabilityMapper {

    public FacultyAvailabilityResponse toDto(FacultyAvailabilityEntity entity) {
        if (entity == null) return null;
        return new FacultyAvailabilityResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                entity.getDayOfWeek(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getAvailabilityType(),
                entity.getIsRecurring(),
                entity.getSpecificDate(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<FacultyAvailabilityResponse> toDtoList(List<FacultyAvailabilityEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
