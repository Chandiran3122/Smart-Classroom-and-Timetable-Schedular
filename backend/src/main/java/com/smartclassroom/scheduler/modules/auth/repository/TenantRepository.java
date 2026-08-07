package com.smartclassroom.scheduler.modules.auth.repository;

import com.smartclassroom.scheduler.modules.auth.entity.TenantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<TenantEntity, String> {
    Optional<TenantEntity> findByCode(String code);
    Optional<TenantEntity> findByDomain(String domain);
}
