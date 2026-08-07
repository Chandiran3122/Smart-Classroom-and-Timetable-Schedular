package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.auth.dto.UserResponse;
import com.smartclassroom.scheduler.modules.auth.entity.UserEntity;
import com.smartclassroom.scheduler.modules.auth.entity.UserStatus;
import com.smartclassroom.scheduler.modules.auth.mapper.UserMapper;
import com.smartclassroom.scheduler.modules.auth.repository.UserRepository;
import com.smartclassroom.scheduler.modules.auth.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(String id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return userMapper.toUserResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return userMapper.toUserResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsersInTenant(String tenantId) {
        return userRepository.findAll().stream()
                .filter(u -> tenantId.equals(u.getTenantId()))
                .map(userMapper::toUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserResponse updateUserStatus(String userId, UserStatus status) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        user.setStatus(status);
        if (status == UserStatus.ACTIVE) {
            user.setIsActive(true);
            user.setFailedLoginAttempts(0);
            user.setAccountLockedUntil(null);
        } else if (status == UserStatus.INACTIVE || status == UserStatus.SUSPENDED) {
            user.setIsActive(false);
        }
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public void lockUserAccount(String userId, int lockMinutes) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setStatus(UserStatus.LOCKED);
            user.setAccountLockedUntil(LocalDateTime.now().plusMinutes(lockMinutes));
            userRepository.save(user);
        });
    }

    @Override
    @Transactional
    public void unlockUserAccount(String userId) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setStatus(UserStatus.ACTIVE);
            user.setFailedLoginAttempts(0);
            user.setAccountLockedUntil(null);
            userRepository.save(user);
        });
    }
}
