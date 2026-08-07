package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.BuildingEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.BuildingMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.BuildingRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.impl.BuildingServiceImpl;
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
class BuildingServiceTest {

    @Mock private BuildingRepository buildingRepository;
    @Mock private BuildingMapper buildingMapper;

    @InjectMocks
    private BuildingServiceImpl buildingService;

    private BuildingCreateRequest createRequest;
    private BuildingEntity entity;
    private BuildingResponse response;

    @BeforeEach
    void setUp() {
        createRequest = new BuildingCreateRequest();
        createRequest.setBuildingCode("ENG-BLD-1");
        createRequest.setBuildingName("Engineering Building 1");
        createRequest.setCampus("North Campus");

        entity = BuildingEntity.builder()
                .id("bld-1")
                .tenantId("tenant-1")
                .buildingCode("ENG-BLD-1")
                .buildingName("Engineering Building 1")
                .campus("North Campus")
                .isDeleted(false)
                .build();

        response = new BuildingResponse();
        response.setId("bld-1");
        response.setBuildingCode("ENG-BLD-1");
        response.setBuildingName("Engineering Building 1");
    }

    @Test
    @DisplayName("Should successfully create a new building")
    void createBuilding_Success() {
        when(buildingRepository.existsByTenantIdAndBuildingCodeAndIsDeletedFalse("tenant-1", "ENG-BLD-1")).thenReturn(false);
        when(buildingRepository.save(any(BuildingEntity.class))).thenReturn(entity);
        when(buildingMapper.toDto(entity)).thenReturn(response);

        BuildingResponse result = buildingService.createBuilding("tenant-1", "user-1", createRequest);

        assertNotNull(result);
        assertEquals("ENG-BLD-1", result.getBuildingCode());
        verify(buildingRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when building code is duplicated")
    void createBuilding_DuplicateCode_ThrowsException() {
        when(buildingRepository.existsByTenantIdAndBuildingCodeAndIsDeletedFalse("tenant-1", "ENG-BLD-1")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> buildingService.createBuilding("tenant-1", "user-1", createRequest));
        verify(buildingRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should retrieve building by ID")
    void getBuildingById_Success() {
        when(buildingRepository.findById("bld-1")).thenReturn(Optional.of(entity));
        when(buildingMapper.toDto(entity)).thenReturn(response);

        BuildingResponse result = buildingService.getBuildingById("bld-1");

        assertNotNull(result);
        assertEquals("bld-1", result.getId());
    }
}
