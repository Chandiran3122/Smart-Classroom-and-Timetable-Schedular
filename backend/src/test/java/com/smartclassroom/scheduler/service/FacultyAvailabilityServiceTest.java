package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.AvailabilityType;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyAvailabilityEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.AvailabilityMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyAvailabilityRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.service.impl.AvailabilityServiceImpl;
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
class FacultyAvailabilityServiceTest {

    @InjectMocks
    private AvailabilityServiceImpl availabilityService;

    @Mock
    private FacultyAvailabilityRepository availabilityRepository;

    @Mock
    private FacultyRepository facultyRepository;

    @Mock
    private AvailabilityMapper availabilityMapper;

    private FacultyAvailabilityRequest request;

    @BeforeEach
    void setUp() {
        request = new FacultyAvailabilityRequest(
                DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(12, 0), AvailabilityType.AVAILABLE, true, null
        );
    }

    @Test
    @DisplayName("Should add availability slot when request is valid")
    void shouldAddAvailabilitySlot() {
        FacultyEntity faculty = FacultyEntity.builder().id("fac-1").tenantId("tenant-1").build();
        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(faculty));

        FacultyAvailabilityEntity entity = FacultyAvailabilityEntity.builder()
                .id("av-1")
                .tenantId("tenant-1")
                .facultyId("fac-1")
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(12, 0))
                .availabilityType(AvailabilityType.AVAILABLE)
                .build();

        when(availabilityRepository.save(any())).thenReturn(entity);
        when(availabilityMapper.toDto(any())).thenReturn(new FacultyAvailabilityResponse("av-1", "tenant-1", "fac-1", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(12, 0), AvailabilityType.AVAILABLE, true, null, null, null));

        FacultyAvailabilityResponse response = availabilityService.addAvailabilitySlot("fac-1", "admin-1", request);

        assertNotNull(response);
        assertEquals("av-1", response.getId());
    }

    @Test
    @DisplayName("Should throw BadRequestException when start time is after end time")
    void shouldThrowExceptionWhenInvalidTimes() {
        FacultyEntity faculty = FacultyEntity.builder().id("fac-1").tenantId("tenant-1").build();
        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(faculty));

        FacultyAvailabilityRequest invalidReq = new FacultyAvailabilityRequest(
                DayOfWeek.MONDAY, LocalTime.of(14, 0), LocalTime.of(9, 0), AvailabilityType.AVAILABLE, true, null
        );

        assertThrows(BadRequestException.class, () -> availabilityService.addAvailabilitySlot("fac-1", "admin-1", invalidReq));
    }
}
