package com.smartclassroom.scheduler.modules.subjectcurriculum.mapper;

import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectSummary;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.CurriculumRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ElectiveMapper {

    private final CurriculumRepository curriculumRepository;
    private final SemesterRepository semesterRepository;

    public ElectiveMapper(CurriculumRepository curriculumRepository, SemesterRepository semesterRepository) {
        this.curriculumRepository = curriculumRepository;
        this.semesterRepository = semesterRepository;
    }

    private String resolveCurriculumName(String curriculumId) {
        if (curriculumId == null) return "N/A";
        return curriculumRepository.findById(curriculumId).map(c -> c.getName()).orElse("Unknown Curriculum");
    }

    private String resolveSemesterName(String semesterId) {
        if (semesterId == null) return "N/A";
        return semesterRepository.findById(semesterId).map(s -> s.getName()).orElse("Unknown Semester");
    }

    public ElectiveGroupResponse toDto(ElectiveGroupEntity entity, List<SubjectSummary> subjects) {
        if (entity == null) return null;
        return new ElectiveGroupResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getCurriculumId(),
                resolveCurriculumName(entity.getCurriculumId()),
                entity.getSemesterId(),
                resolveSemesterName(entity.getSemesterId()),
                entity.getCode(),
                entity.getName(),
                entity.getElectiveType(),
                entity.getMinimumSelection(),
                entity.getMaximumSelection(),
                entity.getTotalCredits(),
                entity.getDescription(),
                entity.getStatus(),
                subjects,
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
