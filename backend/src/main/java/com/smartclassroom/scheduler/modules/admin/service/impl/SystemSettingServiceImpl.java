package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingRequest;
import com.smartclassroom.scheduler.modules.admin.dto.SystemSettingResponse;
import com.smartclassroom.scheduler.modules.admin.entity.SystemSettingEntity;
import com.smartclassroom.scheduler.modules.admin.mapper.SystemSettingMapper;
import com.smartclassroom.scheduler.modules.admin.repository.SystemSettingRepository;
import com.smartclassroom.scheduler.modules.admin.service.SystemSettingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SystemSettingServiceImpl implements SystemSettingService {

    private final SystemSettingRepository systemSettingRepository;
    private final SystemSettingMapper systemSettingMapper;

    public SystemSettingServiceImpl(SystemSettingRepository systemSettingRepository, SystemSettingMapper systemSettingMapper) {
        this.systemSettingRepository = systemSettingRepository;
        this.systemSettingMapper = systemSettingMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SystemSettingResponse> getAllSettings(String tenantId) {
        return systemSettingMapper.toDtoList(systemSettingRepository.findByTenantId(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public SystemSettingResponse getSettingByKey(String tenantId, String key) {
        SystemSettingEntity entity = systemSettingRepository.findByTenantIdAndSettingKey(tenantId, key)
                .orElseThrow(() -> new ResourceNotFoundException("System setting not found for key: " + key));
        return systemSettingMapper.toDto(entity);
    }

    @Override
    @Transactional
    public SystemSettingResponse updateSetting(String tenantId, SystemSettingRequest request) {
        SystemSettingEntity entity = systemSettingRepository.findByTenantIdAndSettingKey(tenantId, request.getSettingKey())
                .orElseGet(() -> SystemSettingEntity.builder()
                        .tenantId(tenantId)
                        .settingKey(request.getSettingKey())
                        .build());

        entity.setSettingValue(request.getSettingValue());
        if (request.getDescription() != null) {
            entity.setDescription(request.getDescription());
        }

        return systemSettingMapper.toDto(systemSettingRepository.save(entity));
    }
}
