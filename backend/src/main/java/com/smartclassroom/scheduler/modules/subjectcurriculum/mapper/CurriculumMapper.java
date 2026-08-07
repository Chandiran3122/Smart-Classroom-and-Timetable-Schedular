package com.smartclassroom.scheduler.modules.subjectcurriculum.mapper;

import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumSubjectResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumSummary;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CurriculumMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final AcademicYearRepository academicYearRepository;

    public CurriculumMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository, AcademicYearRepository academicYearRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.academicYearRepository = academicYearRepository;
    }

    private String resolveDepartmentName(String departmentId) {
        if (departmentId == null) return "N/A";
        return departmentRepository.findById(departmentId).map(d -> d.getName()).orElse("Unknown Department");
    }

    private String resolveProgramName(String programId) {
        if (programId == null) return "N/A";
        return programRepository.findById(programId).map(p -> p.getName()).orElse("Unknown Program");
    }

    private String resolveAcademicYearName(String yearId) {
        if (yearId == null) return "N/A";
        return academicYearRepository.findById(yearId).map(y -> y.getName()).orElse("Unknown Year");
    }

    public CurriculumResponse toDto(CurriculumEntity entity, List<CurriculumSubjectResponse> subjects) {
        if (entity == null) return null;
        return new CurriculumResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getCode(),
                entity.getName(),
                entity.getAcademicRegulation(),
                entity.getAcademicYearId(),
                resolveAcademicYearName(entity.getAcademicYearId()),
                entity.getEffectiveFrom(),
                entity.getEffectiveTo(),
                entity.getTotalCredits(),
                entity.getStatus(),
                entity.getVersionNumber(),
                entity.getDescription(),
                subjects,
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public CurriculumSummary toSummary(CurriculumEntity entity) {
        if (entity == null) return null;
        return new CurriculumSummary(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getAcademicRegulation(),
                entity.getTotalCredits(),
                entity.getStatus()
        );
    }

    public List<CurriculumSummary> toSummaryList(List<CurriculumEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummary).collect(Collectors.toList());
    }
}
