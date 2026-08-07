package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyMentorshipEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MentorshipMapper {

    private final FacultyRepository facultyRepository;

    public MentorshipMapper(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public FacultyMentorshipResponse toDto(FacultyMentorshipEntity entity) {
        if (entity == null) return null;

        FacultyEntity faculty = facultyRepository.findById(entity.getFacultyId()).orElse(null);

        return new FacultyMentorshipResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                faculty != null ? faculty.getFullName() : "Unknown Faculty",
                entity.getBatchId(),
                entity.getSectionId(),
                entity.getMaxMentees(),
                entity.getCurrentMentees(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<FacultyMentorshipResponse> toDtoList(List<FacultyMentorshipEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
