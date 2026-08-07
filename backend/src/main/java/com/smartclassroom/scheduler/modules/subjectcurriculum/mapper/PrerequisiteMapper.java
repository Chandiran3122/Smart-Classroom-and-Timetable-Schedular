package com.smartclassroom.scheduler.modules.subjectcurriculum.mapper;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectPrerequisiteEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PrerequisiteMapper {

    private final SubjectRepository subjectRepository;

    public PrerequisiteMapper(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public PrerequisiteResponse toDto(SubjectPrerequisiteEntity entity) {
        if (entity == null) return null;

        SubjectEntity target = subjectRepository.findById(entity.getSubjectId()).orElse(null);
        SubjectEntity prereq = subjectRepository.findById(entity.getPrerequisiteSubjectId()).orElse(null);

        return new PrerequisiteResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getSubjectId(),
                target != null ? target.getCode() : "N/A",
                target != null ? target.getName() : "Unknown Subject",
                entity.getPrerequisiteSubjectId(),
                prereq != null ? prereq.getCode() : "N/A",
                prereq != null ? prereq.getName() : "Unknown Prerequisite",
                entity.getPrerequisiteType(),
                entity.getMinimumGrade(),
                entity.getIsMandatory(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<PrerequisiteResponse> toDtoList(List<SubjectPrerequisiteEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
