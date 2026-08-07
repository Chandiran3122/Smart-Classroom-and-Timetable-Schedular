package com.smartclassroom.scheduler.modules.structure.mapper;

import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.structure.dto.AcademicTermResponse;
import com.smartclassroom.scheduler.modules.structure.entity.AcademicTermEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AcademicTermMapper {

    private final AcademicYearRepository academicYearRepository;

    public AcademicTermMapper(AcademicYearRepository academicYearRepository) {
        this.academicYearRepository = academicYearRepository;
    }

    private String resolveYearName(String academicYearId) {
        if (academicYearId == null) return "N/A";
        return academicYearRepository.findById(academicYearId)
                .map(y -> y.getName())
                .orElse("Unknown Academic Year");
    }

    public AcademicTermResponse toDto(AcademicTermEntity entity) {
        if (entity == null) return null;
        return new AcademicTermResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getAcademicYearId(),
                resolveYearName(entity.getAcademicYearId()),
                entity.getCode(),
                entity.getName(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getTermType(),
                entity.getIsCurrent(),
                entity.getStatus(),
                entity.getDescription(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<AcademicTermResponse> toDtoList(List<AcademicTermEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
