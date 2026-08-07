package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.BuildingEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.BuildingMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.BuildingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BuildingServiceImpl implements BuildingService {

    private final BuildingRepository buildingRepository;
    private final BuildingMapper buildingMapper;

    public BuildingServiceImpl(BuildingRepository buildingRepository, BuildingMapper buildingMapper) {
        this.buildingRepository = buildingRepository;
        this.buildingMapper = buildingMapper;
    }

    @Override
    @Transactional
    public BuildingResponse createBuilding(String tenantId, String currentUserId, BuildingCreateRequest request) {
        String code = request.getBuildingCode().trim().toUpperCase();
        if (buildingRepository.existsByTenantIdAndBuildingCodeAndIsDeletedFalse(tenantId, code)) {
            throw new BadRequestException("Building code already registered: " + code);
        }

        BuildingEntity entity = BuildingEntity.builder()
                .tenantId(tenantId)
                .buildingCode(code)
                .buildingName(request.getBuildingName().trim())
                .campus(request.getCampus() != null ? request.getCampus() : "Main Campus")
                .address(request.getAddress())
                .numberOfFloors(request.getNumberOfFloors() != null ? request.getNumberOfFloors() : 1)
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : "ACTIVE")
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return buildingMapper.toDto(buildingRepository.save(entity));
    }

    @Override
    @Transactional
    public BuildingResponse updateBuilding(String id, String currentUserId, BuildingUpdateRequest request) {
        BuildingEntity entity = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted building");
        }

        if (request.getBuildingName() != null) entity.setBuildingName(request.getBuildingName().trim());
        if (request.getCampus() != null) entity.setCampus(request.getCampus());
        if (request.getAddress() != null) entity.setAddress(request.getAddress());
        if (request.getNumberOfFloors() != null) entity.setNumberOfFloors(request.getNumberOfFloors());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        entity.setUpdatedBy(currentUserId);
        return buildingMapper.toDto(buildingRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteBuilding(String id, String currentUserId) {
        BuildingEntity entity = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with ID: " + id));

        entity.markDeleted(currentUserId);
        buildingRepository.save(entity);
    }

    @Override
    @Transactional
    public BuildingResponse restoreBuilding(String id, String currentUserId) {
        BuildingEntity entity = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with ID: " + id));

        entity.restore();
        entity.setUpdatedBy(currentUserId);
        return buildingMapper.toDto(buildingRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public BuildingResponse getBuildingById(String id) {
        BuildingEntity entity = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with ID: " + id));
        return buildingMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public BuildingResponse getBuildingByCode(String tenantId, String code) {
        BuildingEntity entity = buildingRepository.findByTenantIdAndBuildingCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with code: " + code));
        return buildingMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BuildingResponse> getAllBuildings(String tenantId) {
        return buildingMapper.toDtoList(buildingRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }
}
