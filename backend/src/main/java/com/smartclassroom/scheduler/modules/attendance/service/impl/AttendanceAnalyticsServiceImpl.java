package com.smartclassroom.scheduler.modules.attendance.service.impl;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceAnalyticsResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceReportResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.event.LowAttendanceDetectedEvent;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceAnalyticsService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service("attendanceModuleAnalyticsServiceImpl")
public class AttendanceAnalyticsServiceImpl implements AttendanceAnalyticsService {

    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;
    private final ApplicationEventPublisher eventPublisher;

    public AttendanceAnalyticsServiceImpl(AttendanceRepository attendanceRepository,
                                           AttendanceMapper attendanceMapper,
                                           ApplicationEventPublisher eventPublisher) {
        this.attendanceRepository = attendanceRepository;
        this.attendanceMapper = attendanceMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public AttendanceAnalyticsResponse getStudentAnalytics(String tenantId, String studentId) {
        List<AttendanceEntity> records = attendanceRepository.findByStudentIdAndIsDeletedFalse(studentId);
        if (records.isEmpty()) {
            return AttendanceAnalyticsResponse.builder()
                    .overallPercentage(0.0)
                    .subjectPercentages(Map.of())
                    .monthlyPercentages(Map.of())
                    .totalClasses(0)
                    .presentCount(0)
                    .absentCount(0)
                    .lateCount(0)
                    .excusedCount(0)
                    .build();
        }

        int total = records.size();
        int present = (int) records.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.PRESENT).count();
        int late = (int) records.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.LATE).count();
        int absent = (int) records.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.ABSENT).count();
        int excused = (int) records.stream().filter(r -> 
                r.getAttendanceStatus() == AttendanceStatus.EXCUSED || 
                r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE || 
                r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
        ).count();

        // Calculate overall percentage
        double overallPct = ((double) (present + late + excused) / total) * 100.0;

        // Group by subject
        Map<String, List<AttendanceEntity>> bySubject = records.stream()
                .collect(Collectors.groupingBy(AttendanceEntity::getSubjectId));
        Map<String, Double> subjectPercentages = new HashMap<>();
        bySubject.forEach((subjId, list) -> {
            long att = list.stream().filter(r -> 
                    r.getAttendanceStatus() == AttendanceStatus.PRESENT || 
                    r.getAttendanceStatus() == AttendanceStatus.LATE ||
                    r.getAttendanceStatus() == AttendanceStatus.EXCUSED ||
                    r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE ||
                    r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
            ).count();
            subjectPercentages.put(subjId, ((double) att / list.size()) * 100.0);
        });

        // Group by month
        Map<String, List<AttendanceEntity>> byMonth = records.stream()
                .collect(Collectors.groupingBy(r -> r.getMarkedTime().getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH)));
        Map<String, Double> monthlyPercentages = new HashMap<>();
        byMonth.forEach((month, list) -> {
            long att = list.stream().filter(r -> 
                    r.getAttendanceStatus() == AttendanceStatus.PRESENT || 
                    r.getAttendanceStatus() == AttendanceStatus.LATE ||
                    r.getAttendanceStatus() == AttendanceStatus.EXCUSED ||
                    r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE ||
                    r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
            ).count();
            monthlyPercentages.put(month, ((double) att / list.size()) * 100.0);
        });

        // Trigger Alert if attendance falls below 75% threshold
        if (overallPct < 75.0) {
            eventPublisher.publishEvent(new LowAttendanceDetectedEvent(this, studentId, overallPct));
        }

        return AttendanceAnalyticsResponse.builder()
                .overallPercentage(Math.round(overallPct * 100.0) / 100.0)
                .subjectPercentages(subjectPercentages)
                .monthlyPercentages(monthlyPercentages)
                .totalClasses(total)
                .presentCount(present)
                .absentCount(absent)
                .lateCount(late)
                .excusedCount(excused)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public AttendanceReportResponse generateAttendanceReport(String tenantId, String filterType, String filterId, LocalDate startDate, LocalDate endDate) {
        LocalDate start = startDate != null ? startDate : LocalDate.now().minusDays(30);
        LocalDate end = endDate != null ? endDate : LocalDate.now();

        LocalDateTime startDt = start.atStartOfDay();
        LocalDateTime endDt = end.atTime(23, 59, 59);

        List<AttendanceEntity> raw = attendanceRepository.findByTenantIdAndMarkedTimeBetweenAndIsDeletedFalse(tenantId, startDt, endDt);

        // Filter based on criteria
        List<AttendanceEntity> filtered = raw.stream().filter(r -> {
            if ("STUDENT".equalsIgnoreCase(filterType)) {
                return filterId.equals(r.getStudentId());
            } else if ("FACULTY".equalsIgnoreCase(filterType)) {
                return filterId.equals(r.getFacultyId());
            } else if ("DEPARTMENT".equalsIgnoreCase(filterType)) {
                return filterId.equals(r.getDepartmentId());
            } else if ("SUBJECT".equalsIgnoreCase(filterType)) {
                return filterId.equals(r.getSubjectId());
            } else if ("ROOM".equalsIgnoreCase(filterType)) {
                return filterId.equals(r.getRoomId());
            }
            return true;
        }).toList();

        List<AttendanceResponse> recordsDto = attendanceMapper.toDtoList(filtered);

        int total = filtered.size();
        int present = (int) filtered.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.PRESENT).count();
        int late = (int) filtered.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.LATE).count();
        int absent = (int) filtered.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.ABSENT).count();
        int excused = (int) filtered.stream().filter(r -> 
                r.getAttendanceStatus() == AttendanceStatus.EXCUSED || 
                r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE || 
                r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
        ).count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRecords", total);
        stats.put("presentCount", present);
        stats.put("lateCount", late);
        stats.put("absentCount", absent);
        stats.put("excusedCount", excused);
        stats.put("attendanceRate", total > 0 ? Math.round(((double) (present + late + excused) / total) * 100.0 * 100.0) / 100.0 : 0.0);

        return AttendanceReportResponse.builder()
                .title("Attendance Report - Filter: " + filterType + " (" + filterId + ")")
                .startDate(start)
                .endDate(end)
                .records(recordsDto)
                .statistics(stats)
                .build();
    }
}
