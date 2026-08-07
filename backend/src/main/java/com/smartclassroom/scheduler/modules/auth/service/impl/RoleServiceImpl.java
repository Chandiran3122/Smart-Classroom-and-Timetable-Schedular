package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.auth.dto.RoleResponse;
import com.smartclassroom.scheduler.modules.auth.entity.PermissionEntity;
import com.smartclassroom.scheduler.modules.auth.entity.RoleEntity;
import com.smartclassroom.scheduler.modules.auth.mapper.RoleMapper;
import com.smartclassroom.scheduler.modules.auth.repository.PermissionRepository;
import com.smartclassroom.scheduler.modules.auth.repository.RoleRepository;
import com.smartclassroom.scheduler.modules.auth.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(RoleRepository roleRepository, PermissionRepository permissionRepository, RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.roleMapper = roleMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {
        return roleMapper.toDtoList(roleRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleByName(String name) {
        RoleEntity role = roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with name: " + name));
        return roleMapper.toDto(role);
    }

    @Override
    @Transactional
    public RoleResponse assignPermissionsToRole(String roleId, List<String> permissionIds) {
        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + roleId));

        List<PermissionEntity> permissions = permissionRepository.findAllById(permissionIds);
        Set<PermissionEntity> permissionSet = new HashSet<>(permissions);
        role.setPermissions(permissionSet);

        return roleMapper.toDto(roleRepository.save(role));
    }
}
