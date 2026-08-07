package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomMaintenanceResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.MaintenanceStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomMaintenanceEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMaintenanceMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomMaintenanceRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.RoomMaintenanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomMaintenanceServiceImpl implements RoomMaintenanceService {

    private final RoomMaintenanceRepository maintenanceRepository;
    private final RoomRepository roomRepository;
    private final RoomMaintenanceMapper maintenanceMapper;

    public RoomMaintenanceServiceImpl(RoomMaintenanceRepository maintenanceRepository, RoomRepository roomRepository, RoomMaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.roomRepository = roomRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    @Override
    @Transactional
    public RoomMaintenanceResponse scheduleMaintenance(String roomId, String currentUserId, RoomMaintenanceRequest request) {
        RoomEntity room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));

        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new BadRequestException("Maintenance end time cannot be before start time");
        }

        RoomMaintenanceEntity entity = RoomMaintenanceEntity.builder()
                .tenantId(room.getTenantId())
                .roomId(roomId)
                .title(request.getTitle().trim())
                .description(request.getDescription())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .maintenanceStatus(request.getMaintenanceStatus() != null ? request.getMaintenanceStatus() : MaintenanceStatus.SCHEDULED)
                .priority(request.getPriority() != null ? request.getPriority() : "NORMAL")
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        room.setCurrentStatus(RoomStatus.UNDER_MAINTENANCE);
        roomRepository.save(room);

        return maintenanceMapper.toDto(maintenanceRepository.save(entity));
    }

    @Override
    @Transactional
    public RoomMaintenanceResponse updateMaintenance(String id, String currentUserId, RoomMaintenanceRequest request) {
        RoomMaintenanceEntity entity = maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance record not found with ID: " + id));

        if (request.getTitle() != null) entity.setTitle(request.getTitle().trim());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getStartTime() != null) entity.setStartTime(request.getStartTime());
        if (request.getEndTime() != null) entity.setEndTime(request.getEndTime());
        if (request.getMaintenanceStatus() != null) entity.setMaintenanceStatus(request.getMaintenanceStatus());
        if (request.getPriority() != null) entity.setPriority(request.getPriority());

        entity.setUpdatedBy(currentUserId);

        if (request.getMaintenanceStatus() == MaintenanceStatus.COMPLETED || request.getMaintenanceStatus() == MaintenanceStatus.CANCELLED) {
            RoomEntity room = roomRepository.findById(entity.getRoomId()).orElse(null);
            if (room != null) {
                room.setCurrentStatus(RoomStatus.AVAILABLE);
                roomRepository.save(room);
            }
        }

        return maintenanceMapper.toDto(maintenanceRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomMaintenanceResponse> getMaintenanceByRoom(String roomId) {
        return maintenanceMapper.toDtoList(maintenanceRepository.findByRoomId(roomId));
    }
}
