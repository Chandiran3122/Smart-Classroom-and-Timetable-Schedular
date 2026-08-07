package com.smartclassroom.scheduler.modules.programcourse.mapper;

import com.smartclassroom.scheduler.modules.auth.repository.UserRepository;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.dto.ProgramResponse;
import com.smartclassroom.scheduler.modules.programcourse.dto.ProgramSummaryResponse;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProgramMapper {

    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    public ProgramMapper(DepartmentRepository departmentRepository, UserRepository userRepository) {
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
    }

    private String resolveDeptName(String departmentId) {
        if (departmentId == null) return "N/A";
        return departmentRepository.findById(departmentId)
                .map(d -> d.getName())
                .orElse("Unknown Department");
    }

    private String resolveCoordinatorName(String coordinatorUserId) {
        if (coordinatorUserId == null) return "Not Assigned";
        return userRepository.findById(coordinatorUserId)
                .map(u -> u.getFirstName() + " " + u.getLastName())
                .orElse("Unknown Coordinator");
    }

    public ProgramResponse toDto(ProgramEntity entity) {
        if (entity == null) return null;
        return new ProgramResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getDepartmentId(),
                resolveDeptName(entity.getDepartmentId()),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getDescription(),
                entity.getProgramLevel(),
                entity.getDuration(),
                entity.getDurationUnit(),
                entity.getCreditsRequired(),
                entity.getCoordinatorUserId(),
                resolveCoordinatorName(entity.getCoordinatorUserId()),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public ProgramSummaryResponse toSummaryDto(ProgramEntity entity) {
        if (entity == null) return null;
        return new ProgramSummaryResponse(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                resolveDeptName(entity.getDepartmentId()),
                entity.getProgramLevel(),
                entity.getStatus()
        );
    }

    public List<ProgramResponse> toDtoList(List<ProgramEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<ProgramSummaryResponse> toSummaryDtoList(List<ProgramEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummaryDto).collect(Collectors.toList());
    }
}
