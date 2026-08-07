package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;

public interface DynamicRegenerationService {

    DynamicRegenerationResponseDto regenerateDailySchedule(DynamicRegenerationRequestDto request);
}
