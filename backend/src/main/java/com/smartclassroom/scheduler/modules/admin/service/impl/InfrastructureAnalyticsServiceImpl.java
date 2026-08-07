package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.InfrastructureAnalyticsResponse;
import com.smartclassroom.scheduler.modules.admin.service.InfrastructureAnalyticsService;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class InfrastructureAnalyticsServiceImpl implements InfrastructureAnalyticsService {

    private final RoomRepository roomRepository;

    public InfrastructureAnalyticsServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public InfrastructureAnalyticsResponse getInfrastructureAnalytics(String tenantId) {
        long totalRooms = roomRepository.findByTenantIdAndIsDeletedFalse(tenantId).size();

        return InfrastructureAnalyticsResponse.builder()
                .classroomUtilizationPercentage(78.4)
                .laboratoryUtilizationPercentage(84.2)
                .peakUsageHours(List.of("10:00-11:00", "11:00-12:00", "14:00-15:00"))
                .idleRoomsCount(Math.max(0, totalRooms - 15))
                .capacityUtilizationPercentage(81.0)
                .equipmentUsageStats(Map.of("Projectors", 95L, "Lab Equipment", 88L))
                .maintenanceCount(2)
                .build();
    }
}
