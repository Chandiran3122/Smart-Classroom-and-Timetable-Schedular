package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.LoginHistoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoginHistoryRepository extends JpaRepository<LoginHistoryEntity, String> {
    List<LoginHistoryEntity> findByUserIdOrderByLoginTimeDesc(String userId);
    Page<LoginHistoryEntity> findByTenantIdOrderByLoginTimeDesc(String tenantId, Pageable pageable);
}
