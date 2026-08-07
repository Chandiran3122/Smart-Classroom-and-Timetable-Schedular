package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.mapper.TimeSlotMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.service.impl.TimeSlotServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TimeSlotServiceTest {

    @Mock private TimeSlotRepository timeSlotRepository;
    @Mock private TimeSlotMapper timeSlotMapper;

    @InjectMocks
    private TimeSlotServiceImpl timeSlotService;

    private TimeSlotRequest request;
    private TimeSlotEntity entity;
    private TimeSlotResponse response;

    @BeforeEach
    void setUp() {
        request = new TimeSlotRequest();
        request.setSlotNumber(1);
        request.setStartTime(LocalTime.of(9, 0));
        request.setEndTime(LocalTime.of(10, 0));
        request.setDurationMinutes(60);
        request.setWorkingDay(DayOfWeek.MONDAY);

        entity = TimeSlotEntity.builder()
                .id("slot-1")
                .tenantId("tenant-1")
                .slotNumber(1)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(10, 0))
                .durationMinutes(60)
                .workingDay(DayOfWeek.MONDAY)
                .status("ACTIVE")
                .build();

        response = new TimeSlotResponse();
        response.setId("slot-1");
        response.setSlotNumber(1);
        response.setWorkingDay(DayOfWeek.MONDAY);
    }

    @Test
    @DisplayName("Should create a time slot successfully")
    void createTimeSlot_Success() {
        when(timeSlotRepository.existsByTenantIdAndSlotNumberAndWorkingDay("tenant-1", 1, DayOfWeek.MONDAY)).thenReturn(false);
        when(timeSlotRepository.save(any(TimeSlotEntity.class))).thenReturn(entity);
        when(timeSlotMapper.toDto(entity)).thenReturn(response);

        TimeSlotResponse result = timeSlotService.createTimeSlot("tenant-1", "user-1", request);

        assertNotNull(result);
        assertEquals(1, result.getSlotNumber());
        verify(timeSlotRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException for duplicate time slot")
    void createTimeSlot_Duplicate_ThrowsException() {
        when(timeSlotRepository.existsByTenantIdAndSlotNumberAndWorkingDay("tenant-1", 1, DayOfWeek.MONDAY)).thenReturn(true);

        assertThrows(BadRequestException.class, () -> timeSlotService.createTimeSlot("tenant-1", "user-1", request));
        verify(timeSlotRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when end time is before start time")
    void createTimeSlot_InvalidTime_ThrowsException() {
        request.setStartTime(LocalTime.of(10, 0));
        request.setEndTime(LocalTime.of(9, 0));
        when(timeSlotRepository.existsByTenantIdAndSlotNumberAndWorkingDay(any(), any(), any())).thenReturn(false);

        assertThrows(BadRequestException.class, () -> timeSlotService.createTimeSlot("tenant-1", "user-1", request));
    }

    @Test
    @DisplayName("Should get time slot by ID")
    void getTimeSlotById_Success() {
        when(timeSlotRepository.findById("slot-1")).thenReturn(Optional.of(entity));
        when(timeSlotMapper.toDto(entity)).thenReturn(response);

        TimeSlotResponse result = timeSlotService.getTimeSlotById("slot-1");
        assertNotNull(result);
        assertEquals("slot-1", result.getId());
    }
}
