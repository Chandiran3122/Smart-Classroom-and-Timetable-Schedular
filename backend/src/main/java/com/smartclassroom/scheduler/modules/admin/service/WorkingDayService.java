package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigRequest;
import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigResponse;

import java.util.List;

public interface WorkingDayService {
    List<WorkingDayConfigResponse> getWorkingDays(String tenantId);
    WorkingDayConfigResponse updateWorkingDay(String tenantId, WorkingDayConfigRequest request);
    List<WorkingDayConfigResponse> initializeDefaultWorkingDays(String tenantId);
}
