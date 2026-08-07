package com.smartclassroom.scheduler.modules.auth.mapper;

import com.smartclassroom.scheduler.modules.auth.dto.UserResponse;
import com.smartclassroom.scheduler.modules.auth.dto.UserSummaryDto;
import com.smartclassroom.scheduler.modules.auth.entity.RoleEntity;
import com.smartclassroom.scheduler.modules.auth.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    private final RoleMapper roleMapper;

    public UserMapper(RoleMapper roleMapper) {
        this.roleMapper = roleMapper;
    }

    public UserResponse toUserResponse(UserEntity entity) {
        if (entity == null) return null;
        return new UserResponse(
                entity.getId(),
                entity.getTenantId(),
                entity.getEmail(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getPhone(),
                entity.getAvatarUrl(),
                entity.getIsActive(),
                entity.getStatus(),
                entity.getEmailVerified(),
                entity.getRoles() != null ? roleMapper.toDtoList(entity.getRoles().stream().toList()) : List.of(),
                entity.getCreatedAt()
        );
    }

    public UserSummaryDto toUserSummaryDto(UserEntity entity) {
        if (entity == null) return null;
        List<String> roleNames = entity.getRoles() != null ?
                entity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toList()) : List.of();

        return new UserSummaryDto(
                entity.getId(),
                entity.getTenantId(),
                entity.getEmail(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getPhone(),
                entity.getAvatarUrl(),
                roleNames
        );
    }
}
