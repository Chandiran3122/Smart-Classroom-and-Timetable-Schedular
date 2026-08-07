package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyQualificationEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class QualificationMapper {

    public FacultyQualificationResponse toDto(FacultyQualificationEntity entity) {
        if (entity == null) return null;
        return new FacultyQualificationResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                entity.getQualificationType(),
                entity.getDegreeName(),
                entity.getInstitutionName(),
                entity.getYearOfPassing(),
                entity.getSpecialization(),
                entity.getGradeOrGpa(),
                entity.getDocumentUrl(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<FacultyQualificationResponse> toDtoList(List<FacultyQualificationEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
