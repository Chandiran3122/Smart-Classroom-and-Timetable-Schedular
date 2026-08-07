package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InfrastructureAnalyticsResponse {
    private double classroomUtilizationPercentage;
    private double laboratoryUtilizationPercentage;
    private List<String> peakUsageHours;
    private long idleRoomsCount;
    private double capacityUtilizationPercentage;
    private Map<String, Long> equipmentUsageStats;
    private long maintenanceCount;
}
