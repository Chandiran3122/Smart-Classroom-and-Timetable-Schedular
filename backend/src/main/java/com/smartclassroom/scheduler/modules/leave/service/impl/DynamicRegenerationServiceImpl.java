package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;
import com.smartclassroom.scheduler.modules.leave.dto.RegenerationRequest;
import com.smartclassroom.scheduler.modules.leave.service.DynamicRegenerationService;
import com.smartclassroom.scheduler.modules.leave.service.RegenerationService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DynamicRegenerationServiceImpl implements DynamicRegenerationService {

    private final RegenerationService regenerationService;

    public DynamicRegenerationServiceImpl(RegenerationService regenerationService) {
        this.regenerationService = regenerationService;
    }

    @Override
    @Transactional
    public DynamicRegenerationResponseDto regenerateDailySchedule(DynamicRegenerationRequestDto request) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String tenantId = userDetails.getTenantId();
        String userId = userDetails.getId();

        RegenerationRequest regenRequest = RegenerationRequest.builder()
                .timetableId(request.getTimetableId())
                .targetDate(request.getTargetDate())
                .autoResolveConflicts(request.isAutoAssignSubstitutes() || request.isAutoReassignRooms())
                .dryRun(false)
                .build();

        return regenerationService.confirmRegeneration(tenantId, userId, regenRequest);
    }
}
