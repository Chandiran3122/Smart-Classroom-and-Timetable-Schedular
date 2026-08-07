package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.dto.UserResponse;
import com.smartclassroom.scheduler.modules.auth.entity.UserStatus;

import java.util.List;

public interface UserService {
    UserResponse getUserById(String id);
    UserResponse getUserByEmail(String email);
    List<UserResponse> getAllUsersInTenant(String tenantId);
    UserResponse updateUserStatus(String userId, UserStatus status);
    void lockUserAccount(String userId, int lockMinutes);
    void unlockUserAccount(String userId);
}
