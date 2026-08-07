package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomAvailabilityResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.AvailabilitySlotType;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomAvailabilityEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomAvailabilityMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomAvailabilityRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.impl.RoomAvailabilityServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomAvailabilityServiceTest {

    @Mock private RoomAvailabilityRepository availabilityRepository;
    @Mock private RoomRepository roomRepository;
    @Mock private RoomAvailabilityMapper availabilityMapper;

    @InjectMocks
    private RoomAvailabilityServiceImpl availabilityService;

    private RoomEntity room;
    private RoomAvailabilityRequest request;
    private RoomAvailabilityEntity entity;
    private RoomAvailabilityResponse response;

    @BeforeEach
    void setUp() {
        room = RoomEntity.builder()
                .id("room-1")
                .tenantId("tenant-1")
                .roomCode("LH-101")
                .build();

        request = new RoomAvailabilityRequest();
        request.setDayOfWeek(DayOfWeek.MONDAY);
        request.setStartTime(LocalTime.of(9, 0));
        request.setEndTime(LocalTime.of(17, 0));
        request.setSlotType(AvailabilitySlotType.AVAILABLE);

        entity = RoomAvailabilityEntity.builder()
                .id("ra-1")
                .tenantId("tenant-1")
                .roomId("room-1")
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .slotType(AvailabilitySlotType.AVAILABLE)
                .build();

        response = new RoomAvailabilityResponse();
        response.setId("ra-1");
        response.setDayOfWeek(DayOfWeek.MONDAY);
        response.setSlotType(AvailabilitySlotType.AVAILABLE);
    }

    @Test
    @DisplayName("Should successfully set room availability grid")
    void setRoomAvailability_Success() {
        when(roomRepository.findById("room-1")).thenReturn(Optional.of(room));
        when(availabilityRepository.saveAll(anyList())).thenReturn(List.of(entity));
        when(availabilityMapper.toDtoList(List.of(entity))).thenReturn(List.of(response));

        List<RoomAvailabilityResponse> result = availabilityService.setRoomAvailability("room-1", "user-1", List.of(request));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(DayOfWeek.MONDAY, result.get(0).getDayOfWeek());
        verify(availabilityRepository, times(1)).deleteByRoomId("room-1");
        verify(availabilityRepository, times(1)).saveAll(anyList());
    }
}
