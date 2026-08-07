package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryAvailabilityMatrix;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.LaboratoryEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;

import com.smartclassroom.scheduler.modules.infrastructure.mapper.LaboratoryMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.LaboratoryRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomAvailabilityRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.LaboratoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LaboratoryServiceImpl implements LaboratoryService {

    private final LaboratoryRepository laboratoryRepository;
    private final DepartmentRepository departmentRepository;
    private final BuildingRepository buildingRepository;
    private final RoomRepository roomRepository;
    private final RoomAvailabilityRepository availabilityRepository;
    private final LaboratoryMapper laboratoryMapper;
    private final RoomAvailabilityMapper availabilityMapper;

    public LaboratoryServiceImpl(LaboratoryRepository laboratoryRepository, DepartmentRepository departmentRepository, BuildingRepository buildingRepository, RoomRepository roomRepository, RoomAvailabilityRepository availabilityRepository, LaboratoryMapper laboratoryMapper, RoomAvailabilityMapper availabilityMapper) {
        this.laboratoryRepository = laboratoryRepository;
        this.departmentRepository = departmentRepository;
        this.buildingRepository = buildingRepository;
        this.roomRepository = roomRepository;
        this.availabilityRepository = availabilityRepository;
        this.laboratoryMapper = laboratoryMapper;
        this.availabilityMapper = availabilityMapper;
    }

    @Override
    @Transactional
    public LaboratoryResponse createLaboratory(String tenantId, String currentUserId, LaboratoryCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (!buildingRepository.existsById(request.getBuildingId())) {
            throw new ResourceNotFoundException("Building not found with ID: " + request.getBuildingId());
        }

        RoomEntity room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + request.getRoomId()));

        String code = request.getLaboratoryCode().trim().toUpperCase();
        if (laboratoryRepository.existsByTenantIdAndLaboratoryCodeAndIsDeletedFalse(tenantId, code)) {
            throw new BadRequestException("Laboratory code already registered: " + code);
        }

        LaboratoryEntity entity = LaboratoryEntity.builder()
                .tenantId(tenantId)
                .laboratoryCode(code)
                .laboratoryName(request.getLaboratoryName().trim())
                .laboratoryType(request.getLaboratoryType())
                .departmentId(request.getDepartmentId())
                .buildingId(request.getBuildingId())
                .roomId(request.getRoomId())
                .capacity(request.getCapacity() != null ? request.getCapacity() : room.getCapacity())
                .supervisorFacultyId(request.getSupervisorFacultyId())
                .safetyLevel(request.getSafetyLevel() != null ? request.getSafetyLevel() : "STANDARD")
                .operatingHours(request.getOperatingHours())
                .status(request.getStatus() != null ? request.getStatus() : "ACTIVE")
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return laboratoryMapper.toDto(laboratoryRepository.save(entity));
    }

    @Override
    @Transactional
    public LaboratoryResponse updateLaboratory(String id, String currentUserId, LaboratoryUpdateRequest request) {
        LaboratoryEntity entity = laboratoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted laboratory");
        }

        if (request.getLaboratoryName() != null) entity.setLaboratoryName(request.getLaboratoryName().trim());
        if (request.getLaboratoryType() != null) entity.setLaboratoryType(request.getLaboratoryType());
        if (request.getCapacity() != null) entity.setCapacity(request.getCapacity());
        if (request.getSupervisorFacultyId() != null) entity.setSupervisorFacultyId(request.getSupervisorFacultyId());
        if (request.getSafetyLevel() != null) entity.setSafetyLevel(request.getSafetyLevel());
        if (request.getOperatingHours() != null) entity.setOperatingHours(request.getOperatingHours());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        entity.setUpdatedBy(currentUserId);
        return laboratoryMapper.toDto(laboratoryRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteLaboratory(String id, String currentUserId) {
        LaboratoryEntity entity = laboratoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setStatus("INACTIVE");
        laboratoryRepository.save(entity);
    }

    @Override
    @Transactional
    public LaboratoryResponse restoreLaboratory(String id, String currentUserId) {
        LaboratoryEntity entity = laboratoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with ID: " + id));

        entity.restore();
        entity.setStatus("ACTIVE");
        entity.setUpdatedBy(currentUserId);
        return laboratoryMapper.toDto(laboratoryRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public LaboratoryResponse getLaboratoryById(String id) {
        LaboratoryEntity entity = laboratoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with ID: " + id));
        return laboratoryMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LaboratoryResponse getLaboratoryByCode(String tenantId, String code) {
        LaboratoryEntity entity = laboratoryRepository.findByTenantIdAndLaboratoryCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with code: " + code));
        return laboratoryMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LaboratoryResponse> getAllLaboratories(String tenantId) {
        return laboratoryMapper.toDtoList(laboratoryRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LaboratoryResponse> getLaboratoriesByDepartment(String tenantId, String departmentId) {
        return laboratoryMapper.toDtoList(laboratoryRepository.findByTenantIdAndDepartmentIdAndIsDeletedFalse(tenantId, departmentId));
    }

    @Override
    @Transactional(readOnly = true)
    public LaboratoryAvailabilityMatrix getLaboratoryAvailabilityMatrix(String labId) {
        LaboratoryEntity lab = laboratoryRepository.findById(labId)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratory not found with ID: " + labId));

        return LaboratoryAvailabilityMatrix.builder()
                .laboratoryId(labId)
                .laboratoryCode(lab.getLaboratoryCode())
                .roomId(lab.getRoomId())
                .capacity(lab.getCapacity())
                .availableSlots(availabilityMapper.toDtoList(availabilityRepository.findByRoomId(lab.getRoomId())))
                .build();
    }
}
