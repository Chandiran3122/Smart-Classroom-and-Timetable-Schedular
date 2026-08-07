package com.smartclassroom.scheduler.modules.subjectcurriculum.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectSummary;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SubjectMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final AcademicTermRepository academicTermRepository;

    public SubjectMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, AcademicTermRepository academicTermRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.academicTermRepository = academicTermRepository;
    }

    private String resolveDepartmentName(String departmentId) {
        if (departmentId == null) return "N/A";
        return departmentRepository.findById(departmentId).map(d -> d.getName()).orElse("Unknown Department");
    }

    private String resolveProgramName(String programId) {
        if (programId == null) return null;
        return programRepository.findById(programId).map(p -> p.getName()).orElse("Unknown Program");
    }

    private String resolveSemesterName(String semesterId) {
        if (semesterId == null) return null;
        return semesterRepository.findById(semesterId).map(s -> s.getName()).orElse("Unknown Semester");
    }

    private String resolveTermName(String termId) {
        if (termId == null) return null;
        return academicTermRepository.findById(termId).map(t -> t.getName()).orElse("Unknown Term");
    }

    public SubjectResponse toDto(SubjectEntity entity) {
        if (entity == null) return null;
        return new SubjectResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getSemesterId(),
                resolveSemesterName(entity.getSemesterId()),
                entity.getAcademicTermId(),
                resolveTermName(entity.getAcademicTermId()),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getDescription(),
                entity.getCredits(),
                entity.getLectureHoursPerWeek(),
                entity.getTutorialHoursPerWeek(),
                entity.getPracticalHoursPerWeek(),
                entity.getTotalWeeklyHours(),
                entity.getSubjectCategory(),
                entity.getSubjectType(),
                entity.getDifficultyLevel(),
                entity.getRequiresLaboratory(),
                entity.getEquipmentTagsJson(),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public SubjectSummary toSummary(SubjectEntity entity) {
        if (entity == null) return null;
        return new SubjectSummary(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getCredits(),
                entity.getSubjectType(),
                entity.getSubjectCategory()
        );
    }

    public List<SubjectResponse> toDtoList(List<SubjectEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<SubjectSummary> toSummaryList(List<SubjectEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummary).collect(Collectors.toList());
    }
}
