package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayResponse;
import com.smartclassroom.scheduler.modules.admin.entity.HolidayEntity;
import com.smartclassroom.scheduler.modules.admin.entity.HolidayType;
import com.smartclassroom.scheduler.modules.admin.mapper.HolidayMapper;
import com.smartclassroom.scheduler.modules.admin.repository.HolidayRepository;
import com.smartclassroom.scheduler.modules.admin.service.impl.HolidayServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HolidayServiceTest {

    @InjectMocks
    private HolidayServiceImpl holidayService;

    @Mock
    private HolidayRepository holidayRepository;

    @Mock
    private HolidayMapper holidayMapper;

    private HolidayCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new HolidayCreateRequest("Independence Day", LocalDate.of(2026, 8, 15), HolidayType.NATIONAL, true, "National Holiday");
    }

    @Test
    @DisplayName("Should create holiday when date is not taken")
    void shouldCreateHoliday() {
        when(holidayRepository.existsByTenantIdAndHolidayDate("tenant-1", LocalDate.of(2026, 8, 15))).thenReturn(false);

        HolidayEntity entity = HolidayEntity.builder()
                .id("hol-1")
                .tenantId("tenant-1")
                .name(createRequest.getName())
                .holidayDate(createRequest.getHolidayDate())
                .holidayType(createRequest.getHolidayType())
                .isRecurring(true)
                .build();

        when(holidayRepository.save(any())).thenReturn(entity);
        when(holidayMapper.toDto(any())).thenReturn(new HolidayResponse("hol-1", "tenant-1", "Independence Day", LocalDate.of(2026, 8, 15), HolidayType.NATIONAL, true, "National Holiday", null));

        HolidayResponse response = holidayService.createHoliday("tenant-1", createRequest);

        assertNotNull(response);
        assertEquals("hol-1", response.getId());
        assertEquals("Independence Day", response.getName());
    }

    @Test
    @DisplayName("Should throw BadRequestException if holiday already exists on same date")
    void shouldThrowExceptionWhenDuplicateHolidayDate() {
        when(holidayRepository.existsByTenantIdAndHolidayDate("tenant-1", LocalDate.of(2026, 8, 15))).thenReturn(true);

        assertThrows(BadRequestException.class, () -> holidayService.createHoliday("tenant-1", createRequest));
    }
}
