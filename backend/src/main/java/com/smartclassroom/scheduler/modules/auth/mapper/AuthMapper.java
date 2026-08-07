package com.smartclassroom.scheduler.modules.auth.mapper;

import com.smartclassroom.scheduler.modules.auth.dto.LoginResponse;
import com.smartclassroom.scheduler.modules.auth.entity.PermissionEntity;
import com.smartclassroom.scheduler.modules.auth.entity.RoleEntity;
import com.smartclassroom.scheduler.modules.auth.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AuthMapper {

    public LoginResponse toLoginResponse(UserEntity user, String token, String refreshToken) {
        if (user == null) return null;

        List<String> roleNames = new ArrayList<>();
        List<String> permissionNames = new ArrayList<>();

        if (user.getRoles() != null) {
            for (RoleEntity role : user.getRoles()) {
                roleNames.add(role.getName());
                if (role.getPermissions() != null) {
                    for (PermissionEntity perm : role.getPermissions()) {
                        if (!permissionNames.contains(perm.getName())) {
                            permissionNames.add(perm.getName());
                        }
                    }
                }
            }
        }

        return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .userId(user.getId())
                .tenantId(user.getTenantId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .roles(roleNames)
                .permissions(permissionNames)
                .build();
    }
}
