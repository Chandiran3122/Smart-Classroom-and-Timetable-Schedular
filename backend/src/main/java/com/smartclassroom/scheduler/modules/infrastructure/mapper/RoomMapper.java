package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomSummary;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RoomMapper {

    private final BuildingRepository buildingRepository;
    private final DepartmentRepository departmentRepository;

    public RoomMapper(BuildingRepository buildingRepository, DepartmentRepository departmentRepository) {
        this.buildingRepository = buildingRepository;
        this.departmentRepository = departmentRepository;
    }

    private String resolveBuildingName(String buildingId) {
        if (buildingId == null) return "Unknown Building";
        return buildingRepository.findById(buildingId).map(b -> b.getBuildingName()).orElse("Unknown Building");
    }

    private String resolveDepartmentName(String deptId) {
        if (deptId == null) return null;
        return departmentRepository.findById(deptId).map(d -> d.getName()).orElse("Unknown Dept");
    }

    public RoomResponse toDto(RoomEntity entity) {
        if (entity == null) return null;
        return new RoomResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getBuildingId(),
                resolveBuildingName(entity.getBuildingId()),
                entity.getRoomCode(),
                entity.getRoomNumber(),
                entity.getRoomName(),
                entity.getFloor(),
                entity.getRoomType(),
                entity.getDepartmentId(),
                resolveDepartmentName(entity.getDepartmentId()),
                entity.getCapacity(),
                entity.getCurrentStatus(),
                entity.getIsAirConditioned(),
                entity.getIsSmartClassroom(),
                entity.getIsProjectorAvailable(),
                entity.getIsWhiteboardAvailable(),
                entity.getIsInternetAvailable(),
                entity.getIsPowerBackup(),
                entity.getIsAccessibilitySupport(),
                entity.getDescription(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public RoomSummary toSummary(RoomEntity entity) {
        if (entity == null) return null;
        return new RoomSummary(
                entity.getId(),
                entity.getRoomCode(),
                entity.getRoomNumber(),
                entity.getBuildingId(),
                resolveBuildingName(entity.getBuildingId()),
                entity.getRoomType(),
                entity.getCapacity(),
                entity.getCurrentStatus()
        );
    }

    public List<RoomResponse> toDtoList(List<RoomEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<RoomSummary> toSummaryList(List<RoomEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toSummary).collect(Collectors.toList());
    }
}
