package com.smartclassroom.scheduler.modules.department.mapper;

import com.smartclassroom.scheduler.modules.auth.repository.UserRepository;
import com.smartclassroom.scheduler.modules.department.dto.DepartmentResponse;
import com.smartclassroom.scheduler.modules.department.dto.DepartmentSummaryResponse;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DepartmentMapper {

    private final UserRepository userRepository;

    public DepartmentMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private String resolveHodName(String hodUserId) {
        if (hodUserId == null) return "Not Assigned";
        return userRepository.findById(hodUserId)
                .map(u -> u.getFirstName() + " " + u.getLastName())
                .orElse("Unknown HOD");
    }

    public DepartmentResponse toDto(DepartmentEntity entity) {
        if (entity == null) return null;
        return new DepartmentResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getDescription(),
                entity.getDepartmentType(),
                entity.getSchoolName(),
                entity.getHodUserId(),
                resolveHodName(entity.getHodUserId()),
                entity.getContactEmail(),
                entity.getContactPhone(),
                entity.getOfficeLocation(),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public DepartmentSummaryResponse toSummaryDto(DepartmentEntity entity) {
        if (entity == null) return null;
        return new DepartmentSummaryResponse(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getShortName(),
                entity.getSchoolName(),
                resolveHodName(entity.getHodUserId()),
                entity.getStatus()
        );
    }

    public List<DepartmentResponse> toDtoList(List<DepartmentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<DepartmentSummaryResponse> toSummaryDtoList(List<DepartmentEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummaryDto).collect(Collectors.toList());
    }
}
