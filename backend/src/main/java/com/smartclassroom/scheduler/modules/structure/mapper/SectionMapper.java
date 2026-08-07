package com.smartclassroom.scheduler.modules.structure.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.SectionResponse;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SectionMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;

    public SectionMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
    }

    private String resolveDeptName(String id) {
        if (id == null) return "N/A";
        return departmentRepository.findById(id).map(d -> d.getName()).orElse("Unknown Department");
    }

    private String resolveProgName(String id) {
        if (id == null) return "N/A";
        return programRepository.findById(id).map(p -> p.getName()).orElse("Unknown Program");
    }

    private String resolveSemName(String id) {
        if (id == null) return "N/A";
        return semesterRepository.findById(id).map(s -> s.getName()).orElse("Unknown Semester");
    }

    public SectionResponse toDto(SectionEntity entity) {
        if (entity == null) return null;
        return new SectionResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDeptName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgName(entity.getProgramId()),
                entity.getSemesterId(),
                resolveSemName(entity.getSemesterId()),
                entity.getAcademicYearId(),
                entity.getCode(),
                entity.getName(),
                entity.getMaxCapacity(),
                entity.getCurrentCapacity(),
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

    public List<SectionResponse> toDtoList(List<SectionEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
