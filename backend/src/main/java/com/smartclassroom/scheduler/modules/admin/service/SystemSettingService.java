package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingRequest;
import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingResponse;

import java.util.List;

public interface SystemSettingService {
    List<SystemSettingResponse> getAllSettings(String tenantId);
    SystemSettingResponse getSettingByKey(String tenantId, String key);
    SystemSettingResponse updateSetting(String tenantId, SystemSettingRequest request);
}
