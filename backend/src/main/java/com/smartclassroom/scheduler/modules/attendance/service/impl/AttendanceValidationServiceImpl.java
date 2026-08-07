package com.smartclassroom.scheduler.modules.attendance.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.entity.RoomGeofenceEntity;
import com.smartclassroom.scheduler.modules.attendance.entity.StudentDeviceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.repository.RoomGeofenceRepository;
import com.smartclassroom.scheduler.modules.attendance.repository.StudentDeviceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceValidationService;
import com.smartclassroom.scheduler.modules.attendance.service.QRCodeService;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceValidationServiceImpl implements AttendanceValidationService {

    private final StudentRepository studentRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final RoomGeofenceRepository geofenceRepository;
    private final StudentDeviceRepository deviceRepository;
    private final AttendanceRepository attendanceRepository;
    private final QRCodeService qrCodeService;

    public AttendanceValidationServiceImpl(StudentRepository studentRepository,
                                           TimetableEntryRepository entryRepository,
                                           TimeSlotRepository timeSlotRepository,
                                           RoomGeofenceRepository geofenceRepository,
                                           StudentDeviceRepository deviceRepository,
                                           AttendanceRepository attendanceRepository,
                                           QRCodeService qrCodeService) {
        this.studentRepository = studentRepository;
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.geofenceRepository = geofenceRepository;
        this.deviceRepository = deviceRepository;
        this.attendanceRepository = attendanceRepository;
        this.qrCodeService = qrCodeService;
    }

    @Override
    @Transactional(readOnly = true)
    public void validateStudentCheckIn(String tenantId, String studentId, AttendanceRequest request) {
        // 1. Fetch Student & Entry
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        // 2. Enrollment Check
        if (!student.getSectionId().equals(entry.getSectionId())) {
            throw new IllegalArgumentException("Student is not enrolled in this section: " + entry.getSectionId());
        }
        if (entry.getBatchId() != null && !entry.getBatchId().equals(student.getBatchId())) {
            throw new IllegalArgumentException("Student does not belong to the batch: " + entry.getBatchId());
        }

        // 3. Timetable Day Match Check
        LocalDateTime checkInTime = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();
        if (!checkInTime.getDayOfWeek().equals(entry.getDayOfWeek())) {
            throw new IllegalArgumentException("Class slot is not scheduled for today: " + entry.getDayOfWeek());
        }

        // 4. Time Window check
        TimeSlotEntity timeSlot = timeSlotRepository.findById(entry.getTimeSlotId())
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found: " + entry.getTimeSlotId()));

        LocalTime nowTime = checkInTime.toLocalTime();
        LocalTime startWithBuffer = timeSlot.getStartTime().minusMinutes(15); // 15 mins early check-in allowed
        LocalTime endLimit = timeSlot.getEndTime().plusMinutes(10); // 10 mins late grace period

        if (nowTime.isBefore(startWithBuffer) || nowTime.isAfter(endLimit)) {
            throw new IllegalArgumentException("Attendance window is closed for this slot.");
        }

        // 5. QR Code Payload Verification
        if (request.getAttendanceSource() == AttendanceSource.QR) {
            if (request.getQrPayload() == null || !qrCodeService.validateQRCode(request.getQrPayload(), entry.getId())) {
                throw new IllegalArgumentException("Invalid or expired QR code.");
            }
        }

        // 6. Geofencing check
        if (request.getAttendanceSource() == AttendanceSource.QR) {
            RoomGeofenceEntity geofence = geofenceRepository.findByRoomId(entry.getRoomId())
                    .orElse(null);

            if (geofence != null) {
                if (request.getLatitude() == null || request.getLongitude() == null) {
                    throw new IllegalArgumentException("GPS coordinates are required for geofenced check-in.");
                }

                double distance = calculateDistance(request.getLatitude(), request.getLongitude(),
                        geofence.getLatitude(), geofence.getLongitude());

                if (distance > geofence.getRadiusMeters()) {
                    throw new IllegalArgumentException("GPS distance validation failed. Student is " + 
                            Math.round(distance) + "m away from classroom (Allowed: " + geofence.getRadiusMeters() + "m).");
                }
            }
        }

        // 7. Device verification & Anti-Proxy checks
        if (request.getDeviceFingerprint() != null && !request.getDeviceFingerprint().isBlank()) {
            List<StudentDeviceEntity> registered = deviceRepository.findByStudentIdAndIsActiveTrue(studentId);
            if (!registered.isEmpty()) {
                boolean matches = registered.stream()
                        .anyMatch(d -> d.getDeviceFingerprint().equals(request.getDeviceFingerprint()));
                if (!matches) {
                    throw new IllegalArgumentException("Unregistered device footprint detected. Anti-proxy validation failed.");
                }
            }

            // Duplicate Device Usage Check (For the same class session on target date)
            LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
            LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);

            List<AttendanceEntity> activeRecords = attendanceRepository.findByTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
                    entry.getId(), startOfDay, endOfDay
            );

            boolean duplicateDeviceUsed = activeRecords.stream()
                    .anyMatch(r -> !studentId.equals(r.getStudentId()) && request.getDeviceFingerprint().equals(r.getDeviceFingerprint()));

            if (duplicateDeviceUsed) {
                throw new IllegalArgumentException("Suspicious login: This device has already marked attendance for another student.");
            }
        }

        // 8. Duplicate Attendance Check
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);
        boolean alreadyMarked = attendanceRepository.existsByStudentIdAndTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
                studentId, entry.getId(), startOfDay, endOfDay
        );

        if (alreadyMarked) {
            throw new IllegalArgumentException("Attendance already registered for this slot today.");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public void validateFacultyCheckIn(String tenantId, String facultyId, AttendanceRequest request) {
        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        if (!entry.getFacultyId().equals(facultyId)) {
            throw new IllegalArgumentException("Faculty ID mismatch: This slot is scheduled for another instructor.");
        }

        LocalDateTime checkInTime = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);

        boolean alreadyMarked = attendanceRepository.existsByFacultyIdAndTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
                facultyId, entry.getId(), startOfDay, endOfDay
        );

        if (alreadyMarked && request.getRemarks() != null && request.getRemarks().contains("CHECK_IN")) {
            throw new IllegalArgumentException("Faculty check-in already recorded for this slot today.");
        }
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000; // Earth radius in meters
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
