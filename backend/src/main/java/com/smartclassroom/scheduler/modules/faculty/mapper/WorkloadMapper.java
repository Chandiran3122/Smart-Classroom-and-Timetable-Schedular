package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyWorkloadResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WorkloadMapper {

    private final FacultyRepository facultyRepository;

    public WorkloadMapper(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public FacultyWorkloadResponse toDto(FacultyWorkloadEntity entity) {
        if (entity == null) return null;

        FacultyEntity faculty = facultyRepository.findById(entity.getFacultyId()).orElse(null);

        return new FacultyWorkloadResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                faculty != null ? faculty.getFullName() : "Unknown Faculty",
                entity.getAcademicTermId(),
                entity.getMaxWeeklyHours(),
                entity.getMinWeeklyHours(),
                entity.getLectureHours(),
                entity.getLabHours(),
                entity.getTutorialHours(),
                entity.getAdminHours(),
                entity.getResearchHours(),
                entity.getMentoringHours(),
                entity.getCurrentAssignedHours(),
                entity.getRemainingCapacity(),
                entity.getIsOverloaded(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<FacultyWorkloadResponse> toDtoList(List<FacultyWorkloadEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
