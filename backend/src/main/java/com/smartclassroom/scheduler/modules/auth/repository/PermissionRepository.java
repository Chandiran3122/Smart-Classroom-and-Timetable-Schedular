package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<PermissionEntity, String> {
    Optional<PermissionEntity> findByName(String name);
    List<PermissionEntity> findByModule(String module);
    boolean existsByName(String name);
}
