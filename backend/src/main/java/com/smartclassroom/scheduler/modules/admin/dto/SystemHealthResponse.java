package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemHealthResponse {
    private String databaseStatus; // UP, DOWN
    private String redisStatus; // UP, DOWN, DISABLED
    private double cacheHitRatePercentage;
    private String apiHealthStatus; // HEALTHY, DEGRADED
    private String schedulerHealthStatus; // ACTIVE, IDLE, PAUSED
    private long jvmMemoryUsageMB;
    private long jvmMaxMemoryMB;
    private double cpuUsagePercentage;
    private double diskSpaceFreeGB;
}
