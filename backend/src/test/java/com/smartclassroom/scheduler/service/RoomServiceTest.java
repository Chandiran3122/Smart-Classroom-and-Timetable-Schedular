package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMaintenanceMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.*;
import com.smartclassroom.scheduler.modules.infrastructure.service.impl.RoomServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock private RoomRepository roomRepository;
    @Mock private BuildingRepository buildingRepository;
    @Mock private RoomAvailabilityRepository availabilityRepository;
    @Mock private RoomMaintenanceRepository maintenanceRepository;
    @Mock private RoomMapper roomMapper;
    @Mock private RoomAvailabilityMapper availabilityMapper;
    @Mock private RoomMaintenanceMapper maintenanceMapper;

    @InjectMocks
    private RoomServiceImpl roomService;

    private RoomCreateRequest createRequest;
    private RoomEntity entity;
    private RoomResponse response;

    @BeforeEach
    void setUp() {
        createRequest = new RoomCreateRequest();
        createRequest.setBuildingId("bld-1");
        createRequest.setRoomCode("LH-101");
        createRequest.setRoomNumber("101");
        createRequest.setRoomType(RoomType.LECTURE_HALL);
        createRequest.setCapacity(60);

        entity = RoomEntity.builder()
                .id("room-1")
                .tenantId("tenant-1")
                .buildingId("bld-1")
                .roomCode("LH-101")
                .roomNumber("101")
                .roomType(RoomType.LECTURE_HALL)
                .capacity(60)
                .currentStatus(RoomStatus.AVAILABLE)
                .isDeleted(false)
                .build();

        response = new RoomResponse();
        response.setId("room-1");
        response.setRoomCode("LH-101");
        response.setRoomType(RoomType.LECTURE_HALL);
        response.setCapacity(60);
    }

    @Test
    @DisplayName("Should successfully create a new room")
    void createRoom_Success() {
        when(buildingRepository.existsById("bld-1")).thenReturn(true);
        when(roomRepository.existsByTenantIdAndRoomCodeAndIsDeletedFalse("tenant-1", "LH-101")).thenReturn(false);
        when(roomRepository.save(any(RoomEntity.class))).thenReturn(entity);
        when(roomMapper.toDto(entity)).thenReturn(response);

        RoomResponse result = roomService.createRoom("tenant-1", "user-1", createRequest);

        assertNotNull(result);
        assertEquals("LH-101", result.getRoomCode());
        verify(roomRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when room code is duplicated")
    void createRoom_DuplicateCode_ThrowsException() {
        when(buildingRepository.existsById("bld-1")).thenReturn(true);
        when(roomRepository.existsByTenantIdAndRoomCodeAndIsDeletedFalse("tenant-1", "LH-101")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> roomService.createRoom("tenant-1", "user-1", createRequest));
        verify(roomRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should retrieve room by ID")
    void getRoomById_Success() {
        when(roomRepository.findById("room-1")).thenReturn(Optional.of(entity));
        when(roomMapper.toDto(entity)).thenReturn(response);

        RoomResponse result = roomService.getRoomById("room-1");

        assertNotNull(result);
        assertEquals("room-1", result.getId());
    }
}
