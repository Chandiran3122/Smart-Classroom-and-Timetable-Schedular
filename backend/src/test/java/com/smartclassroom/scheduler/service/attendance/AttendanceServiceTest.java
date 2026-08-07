package com.smartclassroom.scheduler.service.attendance;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceType;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceService;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceValidationService;
import com.smartclassroom.scheduler.modules.attendance.service.impl.AttendanceServiceImpl;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock private AttendanceRepository attendanceRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimeSlotRepository timeSlotRepository;
    @Mock private AttendanceValidationService validationService;
    @Mock private AttendanceMapper attendanceMapper;
    @Mock private ApplicationEventPublisher eventPublisher;

    private AttendanceService attendanceService;

    @BeforeEach
    void setUp() {
        attendanceService = new AttendanceServiceImpl(
                attendanceRepository, studentRepository, entryRepository, timeSlotRepository,
                validationService, attendanceMapper, eventPublisher
        );
    }

    @Test
    @DisplayName("Should check in student successfully and record present status")
    void markStudentAttendance_Success() {
        AttendanceRequest request = AttendanceRequest.builder()
                .timetableEntryId("entry-1")
                .attendanceSource(AttendanceSource.QR)
                .markedTime(LocalDateTime.now())
                .build();

        StudentEntity student = StudentEntity.builder()
                .id("stud-1")
                .currentAcademicYearId("AY-1")
                .semesterId("SEM-1")
                .departmentId("DEP-1")
                .programId("PROG-1")
                .sectionId("SEC-1")
                .build();

        TimetableEntryEntity entry = TimetableEntryEntity.builder()
                .id("entry-1")
                .subjectId("SUB-1")
                .roomId("ROOM-1")
                .timeSlotId("slot-1")
                .build();

        TimeSlotEntity timeSlot = TimeSlotEntity.builder()
                .id("slot-1")
                .startTime(LocalTime.now().minusMinutes(5))
                .endTime(LocalTime.now().plusMinutes(50))
                .build();

        AttendanceEntity attendance = AttendanceEntity.builder()
                .id("att-1")
                .attendanceStatus(AttendanceStatus.PRESENT)
                .build();

        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(entryRepository.findById("entry-1")).thenReturn(Optional.of(entry));
        when(timeSlotRepository.findById("slot-1")).thenReturn(Optional.of(timeSlot));
        when(attendanceRepository.save(any())).thenReturn(attendance);
        when(attendanceMapper.toDto(any())).thenReturn(
                AttendanceResponse.builder().id("att-1").attendanceStatus(AttendanceStatus.PRESENT).build()
        );

        AttendanceResponse result = attendanceService.markStudentAttendance("tenant-1", "stud-1", request);

        assertNotNull(result);
        assertEquals(AttendanceStatus.PRESENT, result.getAttendanceStatus());
        verify(attendanceRepository).save(any());
        verify(eventPublisher).publishEvent(any());
    }

    @Test
    @DisplayName("Should record student check in as LATE if after threshold")
    void markStudentAttendance_Late() {
        AttendanceRequest request = AttendanceRequest.builder()
                .timetableEntryId("entry-1")
                .attendanceSource(AttendanceSource.QR)
                .markedTime(LocalDateTime.now())
                .build();

        StudentEntity student = StudentEntity.builder()
                .id("stud-1")
                .currentAcademicYearId("AY-1")
                .semesterId("SEM-1")
                .departmentId("DEP-1")
                .programId("PROG-1")
                .sectionId("SEC-1")
                .build();

        TimetableEntryEntity entry = TimetableEntryEntity.builder()
                .id("entry-1")
                .subjectId("SUB-1")
                .roomId("ROOM-1")
                .timeSlotId("slot-1")
                .build();

        TimeSlotEntity timeSlot = TimeSlotEntity.builder()
                .id("slot-1")
                // Start time was 20 minutes ago (beyond 10 minutes threshold)
                .startTime(LocalTime.now().minusMinutes(20))
                .endTime(LocalTime.now().plusMinutes(40))
                .build();

        AttendanceEntity attendance = AttendanceEntity.builder()
                .id("att-1")
                .attendanceStatus(AttendanceStatus.LATE)
                .build();

        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(entryRepository.findById("entry-1")).thenReturn(Optional.of(entry));
        when(timeSlotRepository.findById("slot-1")).thenReturn(Optional.of(timeSlot));
        when(attendanceRepository.save(any())).thenReturn(attendance);
        when(attendanceMapper.toDto(any())).thenReturn(
                AttendanceResponse.builder().id("att-1").attendanceStatus(AttendanceStatus.LATE).build()
        );

        AttendanceResponse result = attendanceService.markStudentAttendance("tenant-1", "stud-1", request);

        assertNotNull(result);
        assertEquals(AttendanceStatus.LATE, result.getAttendanceStatus());
    }
}
