package com.smartclassroom.scheduler.modules.programcourse.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.dto.CourseResponse;
import com.smartclassroom.scheduler.modules.programcourse.dto.CourseSummaryResponse;
import com.smartclassroom.scheduler.modules.programcourse.entity.CourseEntity;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CourseMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;

    public CourseMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
    }

    private String resolveDeptName(String departmentId) {
        if (departmentId == null) return "N/A";
        return departmentRepository.findById(departmentId)
                .map(d -> d.getName())
                .orElse("Unknown Department");
    }

    private String resolveProgramName(String programId) {
        if (programId == null) return "N/A";
        return programRepository.findById(programId)
                .map(p -> p.getName())
                .orElse("Unknown Program");
    }

    public CourseResponse toDto(CourseEntity entity) {
        if (entity == null) return null;
        return new CourseResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDeptName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgramName(entity.getProgramId()),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getCredits(),
                entity.getCourseType(),
                entity.getTheoryHours(),
                entity.getPracticalHours(),
                entity.getTutorialHours(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public CourseSummaryResponse toSummaryDto(CourseEntity entity) {
        if (entity == null) return null;
        return new CourseSummaryResponse(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getCredits(),
                entity.getCourseType(),
                resolveDeptName(entity.getDepartmentId()),
                resolveProgramName(entity.getProgramId()),
                entity.getStatus()
        );
    }

    public List<CourseResponse> toDtoList(List<CourseEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<CourseSummaryResponse> toSummaryDtoList(List<CourseEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummaryDto).collect(Collectors.toList());
    }
}
