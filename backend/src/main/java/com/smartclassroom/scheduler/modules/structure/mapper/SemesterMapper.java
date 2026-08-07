package com.smartclassroom.scheduler.modules.structure.mapper;

import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.SemesterResponse;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SemesterMapper {

    private final ProgramRepository programRepository;
    private final AcademicTermRepository academicTermRepository;

    public SemesterMapper(ProgramRepository programRepository, AcademicTermRepository academicTermRepository) {
        this.programRepository = programRepository;
        this.academicTermRepository = academicTermRepository;
    }

    private String resolveProgramName(String programId) {
        if (programId == null) return "N/A";
        return programRepository.findById(programId)
                .map(p -> p.getName())
                .orElse("Unknown Program");
    }

    private String resolveTermName(String termId) {
        if (termId == null) return "N/A";
        return academicTermRepository.findById(termId)
                .map(t -> t.getName())
                .orElse("Unknown Term");
    }

    public SemesterResponse toDto(SemesterEntity entity) {
        if (entity == null) return null;
        return new SemesterResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getAcademicTermId(),
                resolveTermName(entity.getAcademicTermId()),
                entity.getSemesterNumber(),
                entity.getName(),
                entity.getDuration(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getMaxCredits(),
                entity.getMinCredits(),
                entity.getStatus(),
                entity.getDisplayOrder(),
                entity.getDescription(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<SemesterResponse> toDtoList(List<SemesterEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
