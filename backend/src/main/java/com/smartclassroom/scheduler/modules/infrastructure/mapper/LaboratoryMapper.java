package com.smartclassroom.scheduler.modules.infrastructure.mapper;

import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.LaboratoryEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LaboratoryMapper {

    private final DepartmentRepository departmentRepository;
    private final BuildingRepository buildingRepository;
    private final RoomRepository roomRepository;
    private final FacultyRepository facultyRepository;

    public LaboratoryMapper(DepartmentRepository departmentRepository, BuildingRepository buildingRepository, RoomRepository roomRepository, FacultyRepository facultyRepository) {
        this.departmentRepository = departmentRepository;
        this.buildingRepository = buildingRepository;
        this.roomRepository = roomRepository;
        this.facultyRepository = facultyRepository;
    }

    public LaboratoryResponse toDto(LaboratoryEntity entity) {
        if (entity == null) return null;
        return new LaboratoryResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getLaboratoryCode(),
                entity.getLaboratoryName(),
                entity.getLaboratoryType(),
                entity.getDepartmentId(),
                departmentRepository.findById(entity.getDepartmentId()).map(d -> d.getName()).orElse("Unknown Dept"),
                entity.getBuildingId(),
                buildingRepository.findById(entity.getBuildingId()).map(b -> b.getBuildingName()).orElse("Unknown Building"),
                entity.getRoomId(),
                roomRepository.findById(entity.getRoomId()).map(r -> r.getRoomCode()).orElse("Unknown Room"),
                entity.getCapacity(),
                entity.getSupervisorFacultyId(),
                entity.getSupervisorFacultyId() != null ? facultyRepository.findById(entity.getSupervisorFacultyId()).map(f -> f.getFullName()).orElse("Unknown Faculty") : null,
                entity.getSafetyLevel(),
                entity.getOperatingHours(),
                entity.getStatus(),
                entity.getIsDeleted(),
                entity.getDeletedAt(),
                entity.getDeletedBy(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public List<LaboratoryResponse> toDtoList(List<LaboratoryEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
