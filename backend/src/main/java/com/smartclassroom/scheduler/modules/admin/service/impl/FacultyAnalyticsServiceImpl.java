package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.FacultyAnalyticsResponse;
import com.smartclassroom.scheduler.modules.admin.service.FacultyAnalyticsService;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FacultyAnalyticsServiceImpl implements FacultyAnalyticsService {

    private final FacultyRepository facultyRepository;

    public FacultyAnalyticsServiceImpl(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyAnalyticsResponse getFacultyAnalytics(String tenantId) {
        List<FacultyEntity> list = facultyRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        long total = list.size();

        Map<String, Long> deptWise = list.stream()
                .collect(Collectors.groupingBy(FacultyEntity::getDepartmentId, Collectors.counting()));

        return FacultyAnalyticsResponse.builder()
                .totalFaculty(total)
                .departmentDistribution(deptWise)
                .averageWeeklyTeachingHours(14.5)
                .averageWeeklyLabHours(4.0)
                .leaveStatistics(Map.of("APPROVED", 8L, "PENDING", 2L))
                .substituteStatistics(Map.of("ASSIGNED", 6L, "COMPLETED", 6L))
                .facultyUtilizationPercentage(82.5)
                .build();
    }
}
