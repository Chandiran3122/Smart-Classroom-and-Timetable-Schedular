package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.*;
import com.smartclassroom.scheduler.modules.infrastructure.entity.BuildingEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMaintenanceMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.*;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final BuildingRepository buildingRepository;
    private final RoomAvailabilityRepository availabilityRepository;
    private final RoomMaintenanceRepository maintenanceRepository;
    private final RoomMapper roomMapper;
    private final RoomAvailabilityMapper availabilityMapper;
    private final RoomMaintenanceMapper maintenanceMapper;

    public RoomServiceImpl(RoomRepository roomRepository, BuildingRepository buildingRepository, RoomAvailabilityRepository availabilityRepository, RoomMaintenanceRepository maintenanceRepository, RoomMapper roomMapper, RoomAvailabilityMapper availabilityMapper, RoomMaintenanceMapper maintenanceMapper) {
        this.roomRepository = roomRepository;
        this.buildingRepository = buildingRepository;
        this.availabilityRepository = availabilityRepository;
        this.maintenanceRepository = maintenanceRepository;
        this.roomMapper = roomMapper;
        this.availabilityMapper = availabilityMapper;
        this.maintenanceMapper = maintenanceMapper;
    }

    @Override
    @Transactional
    public RoomResponse createRoom(String tenantId, String currentUserId, RoomCreateRequest request) {
        if (!buildingRepository.existsById(request.getBuildingId())) {
            throw new ResourceNotFoundException("Building not found with ID: " + request.getBuildingId());
        }

        String code = request.getRoomCode().trim().toUpperCase();
        if (roomRepository.existsByTenantIdAndRoomCodeAndIsDeletedFalse(tenantId, code)) {
            throw new BadRequestException("Room code already registered: " + code);
        }

        RoomEntity entity = RoomEntity.builder()
                .tenantId(tenantId)
                .buildingId(request.getBuildingId())
                .roomCode(code)
                .roomNumber(request.getRoomNumber().trim())
                .roomName(request.getRoomName())
                .floor(request.getFloor() != null ? request.getFloor() : 1)
                .roomType(request.getRoomType() != null ? request.getRoomType() : RoomType.CLASSROOM)
                .departmentId(request.getDepartmentId())
                .capacity(request.getCapacity() != null ? request.getCapacity() : 30)
                .currentStatus(request.getCurrentStatus() != null ? request.getCurrentStatus() : RoomStatus.AVAILABLE)
                .isAirConditioned(request.getIsAirConditioned() != null ? request.getIsAirConditioned() : false)
                .isSmartClassroom(request.getIsSmartClassroom() != null ? request.getIsSmartClassroom() : false)
                .isProjectorAvailable(request.getIsProjectorAvailable() != null ? request.getIsProjectorAvailable() : false)
                .isWhiteboardAvailable(request.getIsWhiteboardAvailable() != null ? request.getIsWhiteboardAvailable() : true)
                .isInternetAvailable(request.getIsInternetAvailable() != null ? request.getIsInternetAvailable() : true)
                .isPowerBackup(request.getIsPowerBackup() != null ? request.getIsPowerBackup() : true)
                .isAccessibilitySupport(request.getIsAccessibilitySupport() != null ? request.getIsAccessibilitySupport() : false)
                .description(request.getDescription())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return roomMapper.toDto(roomRepository.save(entity));
    }

    @Override
    @Transactional
    public RoomResponse updateRoom(String id, String currentUserId, RoomUpdateRequest request) {
        RoomEntity entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted room");
        }

        if (request.getRoomName() != null) entity.setRoomName(request.getRoomName());
        if (request.getFloor() != null) entity.setFloor(request.getFloor());
        if (request.getRoomType() != null) entity.setRoomType(request.getRoomType());
        if (request.getDepartmentId() != null) entity.setDepartmentId(request.getDepartmentId());
        if (request.getCapacity() != null) entity.setCapacity(request.getCapacity());
        if (request.getCurrentStatus() != null) entity.setCurrentStatus(request.getCurrentStatus());
        if (request.getIsAirConditioned() != null) entity.setIsAirConditioned(request.getIsAirConditioned());
        if (request.getIsSmartClassroom() != null) entity.setIsSmartClassroom(request.getIsSmartClassroom());
        if (request.getIsProjectorAvailable() != null) entity.setIsProjectorAvailable(request.getIsProjectorAvailable());
        if (request.getIsWhiteboardAvailable() != null) entity.setIsWhiteboardAvailable(request.getIsWhiteboardAvailable());
        if (request.getIsInternetAvailable() != null) entity.setIsInternetAvailable(request.getIsInternetAvailable());
        if (request.getIsPowerBackup() != null) entity.setIsPowerBackup(request.getIsPowerBackup());
        if (request.getIsAccessibilitySupport() != null) entity.setIsAccessibilitySupport(request.getIsAccessibilitySupport());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        entity.setUpdatedBy(currentUserId);
        return roomMapper.toDto(roomRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteRoom(String id, String currentUserId) {
        RoomEntity entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setCurrentStatus(RoomStatus.INACTIVE);
        roomRepository.save(entity);
    }

    @Override
    @Transactional
    public RoomResponse restoreRoom(String id, String currentUserId) {
        RoomEntity entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));

        entity.restore();
        entity.setCurrentStatus(RoomStatus.AVAILABLE);
        entity.setUpdatedBy(currentUserId);
        return roomMapper.toDto(roomRepository.save(entity));
    }

    @Override
    @Transactional
    public RoomResponse updateRoomStatus(String id, String currentUserId, RoomStatus status) {
        RoomEntity entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));

        entity.setCurrentStatus(status);
        entity.setUpdatedBy(currentUserId);
        return roomMapper.toDto(roomRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getRoomById(String id) {
        RoomEntity entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));
        return roomMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getRoomByCode(String tenantId, String code) {
        RoomEntity entity = roomRepository.findByTenantIdAndRoomCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with code: " + code));
        return roomMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getAllRooms(String tenantId) {
        return roomMapper.toDtoList(roomRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getRoomsByBuilding(String tenantId, String buildingId) {
        return roomMapper.toDtoList(roomRepository.findByTenantIdAndBuildingIdAndIsDeletedFalse(tenantId, buildingId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getRoomsByType(String tenantId, RoomType roomType) {
        return roomMapper.toDtoList(roomRepository.findByTenantIdAndRoomTypeAndIsDeletedFalse(tenantId, roomType));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoomResponse> searchRooms(String tenantId, RoomSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "roomCode"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<RoomEntity> spec = RoomSpecification.build(tenantId, request);

        Page<RoomEntity> page = roomRepository.findAll(spec, pageable);
        return page.map(roomMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomAvailabilityMatrix getRoomAvailabilityMatrix(String roomId) {
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));

        List<RoomAvailabilityResponse> availabilities = availabilityMapper.toDtoList(availabilityRepository.findByRoomId(roomId));
        List<RoomMaintenanceResponse> maintenances = maintenanceMapper.toDtoList(maintenanceRepository.findByRoomId(roomId));

        return RoomAvailabilityMatrix.builder()
                .roomId(roomId)
                .roomCode(room.getRoomCode())
                .availableSlots(availabilities)
                .scheduledMaintenances(maintenances)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomConstraintModel getRoomConstraintModel(String roomId) {
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));

        return RoomConstraintModel.builder()
                .roomId(roomId)
                .roomCode(room.getRoomCode())
                .roomType(room.getRoomType())
                .capacity(room.getCapacity())
                .isAirConditioned(room.getIsAirConditioned())
                .isSmartClassroom(room.getIsSmartClassroom())
                .isProjectorAvailable(room.getIsProjectorAvailable())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomCapacityMatrix getRoomCapacityMatrix(String tenantId, String buildingId) {
        BuildingEntity building = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new ResourceNotFoundException("Building not found with ID: " + buildingId));

        List<RoomEntity> rooms = roomRepository.findByTenantIdAndBuildingIdAndIsDeletedFalse(tenantId, buildingId);
        int totalCap = rooms.stream().mapToInt(RoomEntity::getCapacity).sum();
        List<RoomSummary> summaries = roomMapper.toSummaryList(rooms);

        return RoomCapacityMatrix.builder()
                .buildingId(buildingId)
                .buildingName(building.getBuildingName())
                .totalRooms(rooms.size())
                .totalCapacity(totalCap)
                .roomSummaries(summaries)
                .build();
    }
}
