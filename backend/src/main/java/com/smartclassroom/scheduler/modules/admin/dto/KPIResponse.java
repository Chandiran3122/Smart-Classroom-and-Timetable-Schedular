package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KPIResponse {
    private Map<String, Object> institutionKPIs;
    private Map<String, Object> academicKPIs;
    private Map<String, Object> attendanceKPIs;
    private Map<String, Object> facultyKPIs;
    private Map<String, Object> infrastructureKPIs;
    private Map<String, Object> aiOptimizationKPIs;
    private Map<String, Object> operationalKPIs;
}
