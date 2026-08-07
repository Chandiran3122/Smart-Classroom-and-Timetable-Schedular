package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentConstraintModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentStatus;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.EquipmentMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.EquipmentRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.EquipmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final RoomRepository roomRepository;
    private final EquipmentMapper equipmentMapper;

    public EquipmentServiceImpl(EquipmentRepository equipmentRepository, RoomRepository roomRepository, EquipmentMapper equipmentMapper) {
        this.equipmentRepository = equipmentRepository;
        this.roomRepository = roomRepository;
        this.equipmentMapper = equipmentMapper;
    }

    @Override
    @Transactional
    public EquipmentResponse createEquipment(String tenantId, String currentUserId, EquipmentCreateRequest request) {
        String asset = request.getAssetNumber().trim().toUpperCase();
        if (equipmentRepository.existsByTenantIdAndAssetNumber(tenantId, asset)) {
            throw new BadRequestException("Asset number already registered: " + asset);
        }

        if (request.getAssignedRoomId() != null && !request.getAssignedRoomId().isEmpty()) {
            if (!roomRepository.existsById(request.getAssignedRoomId())) {
                throw new ResourceNotFoundException("Room not found with ID: " + request.getAssignedRoomId());
            }
        }

        EquipmentEntity entity = EquipmentEntity.builder()
                .tenantId(tenantId)
                .assetNumber(asset)
                .serialNumber(request.getSerialNumber())
                .name(request.getName().trim())
                .category(request.getCategory())
                .purchaseDate(request.getPurchaseDate())
                .warrantyExpiryDate(request.getWarrantyExpiryDate())
                .lastMaintenanceDate(request.getLastMaintenanceDate())
                .assignedRoomId(request.getAssignedRoomId())
                .equipmentStatus(request.getEquipmentStatus() != null ? request.getEquipmentStatus() : EquipmentStatus.OPERATIONAL)
                .remarks(request.getRemarks())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return equipmentMapper.toDto(equipmentRepository.save(entity));
    }

    @Override
    @Transactional
    public EquipmentResponse updateEquipment(String id, String currentUserId, EquipmentUpdateRequest request) {
        EquipmentEntity entity = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found with ID: " + id));

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getCategory() != null) entity.setCategory(request.getCategory());
        if (request.getPurchaseDate() != null) entity.setPurchaseDate(request.getPurchaseDate());
        if (request.getWarrantyExpiryDate() != null) entity.setWarrantyExpiryDate(request.getWarrantyExpiryDate());
        if (request.getLastMaintenanceDate() != null) entity.setLastMaintenanceDate(request.getLastMaintenanceDate());
        if (request.getAssignedRoomId() != null) {
            if (!request.getAssignedRoomId().isEmpty() && !roomRepository.existsById(request.getAssignedRoomId())) {
                throw new ResourceNotFoundException("Room not found with ID: " + request.getAssignedRoomId());
            }
            entity.setAssignedRoomId(request.getAssignedRoomId().isEmpty() ? null : request.getAssignedRoomId());
        }
        if (request.getEquipmentStatus() != null) entity.setEquipmentStatus(request.getEquipmentStatus());
        if (request.getRemarks() != null) entity.setRemarks(request.getRemarks());

        entity.setUpdatedBy(currentUserId);
        return equipmentMapper.toDto(equipmentRepository.save(entity));
    }

    @Override
    @Transactional
    public void deleteEquipment(String id) {
        if (!equipmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Equipment not found with ID: " + id);
        }
        equipmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public EquipmentResponse getEquipmentById(String id) {
        EquipmentEntity entity = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found with ID: " + id));
        return equipmentMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public EquipmentResponse getEquipmentByAssetNumber(String tenantId, String assetNumber) {
        EquipmentEntity entity = equipmentRepository.findByTenantIdAndAssetNumber(tenantId, assetNumber.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found with asset number: " + assetNumber));
        return equipmentMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipmentResponse> getAllEquipment(String tenantId) {
        return equipmentMapper.toDtoList(equipmentRepository.findByTenantId(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipmentResponse> getEquipmentByRoom(String roomId) {
        return equipmentMapper.toDtoList(equipmentRepository.findByAssignedRoomId(roomId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipmentResponse> getEquipmentByCategory(String tenantId, EquipmentCategory category) {
        return equipmentMapper.toDtoList(equipmentRepository.findByTenantIdAndCategory(tenantId, category));
    }

    @Override
    @Transactional(readOnly = true)
    public EquipmentConstraintModel getEquipmentConstraintModel(String roomId) {
        List<EquipmentEntity> list = equipmentRepository.findByAssignedRoomId(roomId);
        List<EquipmentCategory> categories = list.stream().map(EquipmentEntity::getCategory).distinct().collect(Collectors.toList());

        return EquipmentConstraintModel.builder()
                .roomId(roomId)
                .availableEquipmentCategories(categories)
                .build();
    }
}
