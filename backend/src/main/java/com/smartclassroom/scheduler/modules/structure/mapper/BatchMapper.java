package com.smartclassroom.scheduler.modules.structure.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.BatchResponse;
import com.smartclassroom.scheduler.modules.structure.entity.BatchEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BatchMapper {

    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;

    public BatchMapper(DepartmentRepository departmentRepository, ProgramRepository programRepository) {
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
    }

    private String resolveDeptName(String id) {
        if (id == null) return "N/A";
        return departmentRepository.findById(id).map(d -> d.getName()).orElse("Unknown Department");
    }

    private String resolveProgName(String id) {
        if (id == null) return "N/A";
        return programRepository.findById(id).map(p -> p.getName()).orElse("Unknown Program");
    }

    public BatchResponse toDto(BatchEntity entity) {
        if (entity == null) return null;
        return new BatchResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDeptName(entity.getDepartmentId()),
                entity.getProgramId(),
                resolveProgName(entity.getProgramId()),
                entity.getSemesterId(),
                entity.getSectionId(),
                entity.getCode(),
                entity.getName(),
                entity.getAdmissionYear(),
                entity.getGraduationYear(),
                entity.getCurrentStrength(),
                entity.getMaxStrength(),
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

    public List<BatchResponse> toDtoList(List<BatchEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
