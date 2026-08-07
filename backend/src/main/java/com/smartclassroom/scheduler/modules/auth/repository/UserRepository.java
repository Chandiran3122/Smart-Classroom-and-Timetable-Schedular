package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
    Optional<UserEntity> findByTenantIdAndEmail(String tenantId, String email);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByTenantIdAndEmail(String tenantId, String email);
}
