package com.smartclassroom.scheduler.modules.admin.repository;

import com.smartclassroom.scheduler.modules.admin.entity.StoredFileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoredFileRepository extends JpaRepository<StoredFileEntity, String> {
    List<StoredFileEntity> findByTenantId(String tenantId);
}
