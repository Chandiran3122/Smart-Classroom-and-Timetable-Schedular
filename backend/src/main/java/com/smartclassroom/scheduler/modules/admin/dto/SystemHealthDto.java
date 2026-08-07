package com.smartclassroom.scheduler.modules.admin.dto;

public class SystemHealthDto {
    private String databaseStatus;
    private String redisStatus;
    private String applicationStatus;
    private String apiStatus;
    private double memoryUsagePercent;
    private double cpuUsagePercent;
    private double diskUsagePercent;
    private long freeMemoryMb;
    private long totalMemoryMb;

    public SystemHealthDto() {
    }

    public SystemHealthDto(String databaseStatus, String redisStatus, String applicationStatus, String apiStatus, double memoryUsagePercent, double cpuUsagePercent, double diskUsagePercent, long freeMemoryMb, long totalMemoryMb) {
        this.databaseStatus = databaseStatus;
        this.redisStatus = redisStatus;
        this.applicationStatus = applicationStatus;
        this.apiStatus = apiStatus;
        this.memoryUsagePercent = memoryUsagePercent;
        this.cpuUsagePercent = cpuUsagePercent;
        this.diskUsagePercent = diskUsagePercent;
        this.freeMemoryMb = freeMemoryMb;
        this.totalMemoryMb = totalMemoryMb;
    }

    public String getDatabaseStatus() { return databaseStatus; }
    public void setDatabaseStatus(String databaseStatus) { this.databaseStatus = databaseStatus; }

    public String getRedisStatus() { return redisStatus; }
    public void setRedisStatus(String redisStatus) { this.redisStatus = redisStatus; }

    public String getApplicationStatus() { return applicationStatus; }
    public void setApplicationStatus(String applicationStatus) { this.applicationStatus = applicationStatus; }

    public String getApiStatus() { return apiStatus; }
    public void setApiStatus(String apiStatus) { this.apiStatus = apiStatus; }

    public double getMemoryUsagePercent() { return memoryUsagePercent; }
    public void setMemoryUsagePercent(double memoryUsagePercent) { this.memoryUsagePercent = memoryUsagePercent; }

    public double getCpuUsagePercent() { return cpuUsagePercent; }
    public void setCpuUsagePercent(double cpuUsagePercent) { this.cpuUsagePercent = cpuUsagePercent; }

    public double getDiskUsagePercent() { return diskUsagePercent; }
    public void setDiskUsagePercent(double diskUsagePercent) { this.diskUsagePercent = diskUsagePercent; }

    public long getFreeMemoryMb() { return freeMemoryMb; }
    public void setFreeMemoryMb(long freeMemoryMb) { this.freeMemoryMb = freeMemoryMb; }

    public long getTotalMemoryMb() { return totalMemoryMb; }
    public void setTotalMemoryMb(long totalMemoryMb) { this.totalMemoryMb = totalMemoryMb; }
}
