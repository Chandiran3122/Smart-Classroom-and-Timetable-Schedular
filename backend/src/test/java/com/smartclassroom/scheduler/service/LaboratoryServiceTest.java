package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.LaboratoryEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.LaboratoryMapper;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.LaboratoryRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomAvailabilityRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.impl.LaboratoryServiceImpl;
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
class LaboratoryServiceTest {

    @Mock private LaboratoryRepository laboratoryRepository;
    @Mock private DepartmentRepository departmentRepository;
    @Mock private BuildingRepository buildingRepository;
    @Mock private RoomRepository roomRepository;
    @Mock private RoomAvailabilityRepository availabilityRepository;
    @Mock private LaboratoryMapper laboratoryMapper;
    @Mock private RoomAvailabilityMapper availabilityMapper;

    @InjectMocks
    private LaboratoryServiceImpl laboratoryService;

    private LaboratoryCreateRequest createRequest;
    private RoomEntity room;
    private LaboratoryEntity entity;
    private LaboratoryResponse response;

    @BeforeEach
    void setUp() {
        createRequest = new LaboratoryCreateRequest();
        createRequest.setLaboratoryCode("CS-LAB-1");
        createRequest.setLaboratoryName("Computer Science Lab 1");
        createRequest.setLaboratoryType(RoomType.COMPUTER_LAB);
        createRequest.setDepartmentId("dept-1");
        createRequest.setBuildingId("bld-1");
        createRequest.setRoomId("room-1");
        createRequest.setCapacity(35);

        room = RoomEntity.builder()
                .id("room-1")
                .capacity(35)
                .build();

        entity = LaboratoryEntity.builder()
                .id("lab-1")
                .tenantId("tenant-1")
                .laboratoryCode("CS-LAB-1")
                .laboratoryName("Computer Science Lab 1")
                .laboratoryType(RoomType.COMPUTER_LAB)
                .capacity(35)
                .status("ACTIVE")
                .isDeleted(false)
                .build();

        response = new LaboratoryResponse();
        response.setId("lab-1");
        response.setLaboratoryCode("CS-LAB-1");
        response.setLaboratoryType(RoomType.COMPUTER_LAB);
        response.setCapacity(35);
    }

    @Test
    @DisplayName("Should successfully create a new laboratory")
    void createLaboratory_Success() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(buildingRepository.existsById("bld-1")).thenReturn(true);
        when(roomRepository.findById("room-1")).thenReturn(Optional.of(room));
        when(laboratoryRepository.existsByTenantIdAndLaboratoryCodeAndIsDeletedFalse("tenant-1", "CS-LAB-1")).thenReturn(false);
        when(laboratoryRepository.save(any(LaboratoryEntity.class))).thenReturn(entity);
        when(laboratoryMapper.toDto(entity)).thenReturn(response);

        LaboratoryResponse result = laboratoryService.createLaboratory("tenant-1", "user-1", createRequest);

        assertNotNull(result);
        assertEquals("CS-LAB-1", result.getLaboratoryCode());
        verify(laboratoryRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when lab code is duplicated")
    void createLaboratory_DuplicateCode_ThrowsException() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(buildingRepository.existsById("bld-1")).thenReturn(true);
        when(roomRepository.findById("room-1")).thenReturn(Optional.of(room));
        when(laboratoryRepository.existsByTenantIdAndLaboratoryCodeAndIsDeletedFalse("tenant-1", "CS-LAB-1")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> laboratoryService.createLaboratory("tenant-1", "user-1", createRequest));
        verify(laboratoryRepository, never()).save(any());
    }
}
