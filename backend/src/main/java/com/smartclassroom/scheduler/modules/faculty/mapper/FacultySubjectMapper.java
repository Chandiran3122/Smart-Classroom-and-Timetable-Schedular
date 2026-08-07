package com.smartclassroom.scheduler.modules.faculty.mapper;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FacultySubjectMapper {

    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;

    public FacultySubjectMapper(FacultyRepository facultyRepository, SubjectRepository subjectRepository) {
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
    }

    public FacultySubjectResponse toDto(FacultySubjectEntity entity) {
        if (entity == null) return null;

        FacultyEntity faculty = facultyRepository.findById(entity.getFacultyId()).orElse(null);
        SubjectEntity subject = subjectRepository.findById(entity.getSubjectId()).orElse(null);

        return new FacultySubjectResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getFacultyId(),
                faculty != null ? faculty.getFullName() : "Unknown Faculty",
                entity.getSubjectId(),
                subject != null ? subject.getCode() : "N/A",
                subject != null ? subject.getName() : "Unknown Subject",
                entity.getTeachingPriority(),
                entity.getIsQualified(),
                entity.getMinQualificationMet(),
                entity.getMaxTeachingHoursPerWeek(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<FacultySubjectResponse> toDtoList(List<FacultySubjectEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
