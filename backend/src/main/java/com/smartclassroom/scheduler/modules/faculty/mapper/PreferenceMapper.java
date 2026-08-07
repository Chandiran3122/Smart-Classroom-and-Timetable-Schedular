package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyPreferenceResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyPreferenceEntity;
import org.springframework.stereotype.Component;

@Component
public class PreferenceMapper {

    public FacultyPreferenceResponse toDto(FacultyPreferenceEntity entity) {
        if (entity == null) return null;
        return new FacultyPreferenceResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                entity.getPreferredShift(),
                entity.getMaxConsecutiveClasses(),
                entity.getMaxDailyClasses(),
                entity.getMaxContinuousHours(),
                entity.getPreferredBreakTimeJson(),
                entity.getPreferredClassroomTypesJson(),
                entity.getPreferredLaboratoryTypesJson(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
