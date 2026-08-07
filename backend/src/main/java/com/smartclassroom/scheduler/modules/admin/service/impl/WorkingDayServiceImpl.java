package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigRequest;
import com.smartclassroom.scheduler.modules.admin.dto.WorkingDayConfigResponse;
import com.smartclassroom.scheduler.modules.admin.entity.WorkingDayConfigEntity;
import com.smartclassroom.scheduler.modules.admin.mapper.WorkingDayMapper;
import com.smartclassroom.scheduler.modules.admin.repository.WorkingDayConfigRepository;
import com.smartclassroom.scheduler.modules.admin.service.WorkingDayService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class WorkingDayServiceImpl implements WorkingDayService {

    private static final String[] DAYS = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"};

    private final WorkingDayConfigRepository workingDayConfigRepository;
    private final WorkingDayMapper workingDayMapper;

    public WorkingDayServiceImpl(WorkingDayConfigRepository workingDayConfigRepository, WorkingDayMapper workingDayMapper) {
        this.workingDayConfigRepository = workingDayConfigRepository;
        this.workingDayMapper = workingDayMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkingDayConfigResponse> getWorkingDays(String tenantId) {
        List<WorkingDayConfigEntity> list = workingDayConfigRepository.findByTenantId(tenantId);
        if (list.isEmpty()) {
            return initializeDefaultWorkingDays(tenantId);
        }
        return workingDayMapper.toDtoList(list);
    }

    @Override
    @Transactional
    public WorkingDayConfigResponse updateWorkingDay(String tenantId, WorkingDayConfigRequest request) {
        if (request.getStartTime().isAfter(request.getEndTime())) {
            throw new BadRequestException("Working start time must be before end time");
        }

        if (request.getLunchStartTime().isAfter(request.getLunchEndTime())) {
            throw new BadRequestException("Lunch start time must be before lunch end time");
        }

        WorkingDayConfigEntity entity = workingDayConfigRepository.findByTenantIdAndDayOfWeek(tenantId, request.getDayOfWeek().toUpperCase())
                .orElseGet(() -> WorkingDayConfigEntity.builder()
                        .tenantId(tenantId)
                        .dayOfWeek(request.getDayOfWeek().toUpperCase())
                        .build());

        entity.setIsWorkingDay(request.getIsWorkingDay());
        entity.setStartTime(request.getStartTime());
        entity.setEndTime(request.getEndTime());
        entity.setLunchStartTime(request.getLunchStartTime());
        entity.setLunchEndTime(request.getLunchEndTime());

        return workingDayMapper.toDto(workingDayConfigRepository.save(entity));
    }

    @Override
    @Transactional
    public List<WorkingDayConfigResponse> initializeDefaultWorkingDays(String tenantId) {
        List<WorkingDayConfigEntity> result = new ArrayList<>();
        for (String day : DAYS) {
            boolean isWeekend = "SATURDAY".equals(day) || "SUNDAY".equals(day);
            WorkingDayConfigEntity entity = WorkingDayConfigEntity.builder()
                    .tenantId(tenantId)
                    .dayOfWeek(day)
                    .isWorkingDay(!isWeekend)
                    .startTime(LocalTime.of(8, 0))
                    .endTime(LocalTime.of(17, 0))
                    .lunchStartTime(LocalTime.of(12, 0))
                    .lunchEndTime(LocalTime.of(13, 0))
                    .build();
            result.add(workingDayConfigRepository.save(entity));
        }
        return workingDayMapper.toDtoList(result);
    }
}
