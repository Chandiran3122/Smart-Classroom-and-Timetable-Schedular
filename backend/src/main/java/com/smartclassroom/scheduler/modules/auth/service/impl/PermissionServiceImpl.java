package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.auth.dto.PermissionResponse;
import com.smartclassroom.scheduler.modules.auth.entity.PermissionEntity;
import com.smartclassroom.scheduler.modules.auth.mapper.PermissionMapper;
import com.smartclassroom.scheduler.modules.auth.repository.PermissionRepository;
import com.smartclassroom.scheduler.modules.auth.service.PermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    public PermissionServiceImpl(PermissionRepository permissionRepository, PermissionMapper permissionMapper) {
        this.permissionRepository = permissionRepository;
        this.permissionMapper = permissionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermissionResponse> getAllPermissions() {
        return permissionMapper.toDtoList(permissionRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermissionResponse> getPermissionsByModule(String module) {
        return permissionMapper.toDtoList(permissionRepository.findByModule(module));
    }

    @Override
    @Transactional
    public PermissionResponse createPermission(String name, String description, String module) {
        if (permissionRepository.existsByName(name)) {
            throw new BadRequestException("Permission already exists with name: " + name);
        }

        PermissionEntity entity = PermissionEntity.builder()
                .name(name.toUpperCase())
                .description(description)
                .module(module != null ? module.toUpperCase() : "SYSTEM")
                .build();

        return permissionMapper.toDto(permissionRepository.save(entity));
    }
}
