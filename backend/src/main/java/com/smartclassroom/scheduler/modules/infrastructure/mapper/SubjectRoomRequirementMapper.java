package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.SubjectRoomRequirementEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SubjectRoomRequirementMapper {

    private final SubjectRepository subjectRepository;

    public SubjectRoomRequirementMapper(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public SubjectRoomRequirementResponse toDto(SubjectRoomRequirementEntity entity) {
        if (entity == null) return null;

        SubjectEntity subject = subjectRepository.findById(entity.getSubjectId()).orElse(null);

        return new SubjectRoomRequirementResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getSubjectId(),
                subject != null ? subject.getCode() : "N/A",
                subject != null ? subject.getName() : "Unknown Subject",
                entity.getRequiredRoomType(),
                entity.getRequiresLaboratory(),
                entity.getRequiredEquipmentCategory(),
                entity.getMinSeatingCapacity(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<SubjectRoomRequirementResponse> toDtoList(List<SubjectRoomRequirementEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
