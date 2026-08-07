package com.smartclassroom.scheduler.modules.masterdata.repository;

import com.smartclassroom.scheduler.modules.masterdata.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("masterdataDepartmentRepository")
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, String> {
    List<DepartmentEntity> findByTenantId(String tenantId);
    Optional<DepartmentEntity> findByTenantIdAndCode(String tenantId, String code);
}
