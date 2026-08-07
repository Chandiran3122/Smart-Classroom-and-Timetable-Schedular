package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;
import com.smartclassroom.scheduler.modules.leave.dto.RegenerationPreviewResponse;
import com.smartclassroom.scheduler.modules.leave.dto.RegenerationRequest;

public interface RegenerationService {

    RegenerationPreviewResponse previewRegeneration(RegenerationRequest request);

    DynamicRegenerationResponseDto confirmRegeneration(String tenantId, String userId, RegenerationRequest request);

    void rollbackRegeneration(String tenantId, String snapshotId);
}
