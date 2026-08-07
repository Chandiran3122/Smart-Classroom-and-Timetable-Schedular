package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SemesterRepository extends JpaRepository<SemesterEntity, String>, JpaSpecificationExecutor<SemesterEntity> {
    Optional<SemesterEntity> findByProgramIdAndSemesterNumberAndIsDeletedFalse(String programId, Integer semesterNumber);
    List<SemesterEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<SemesterEntity> findByTenantIdAndProgramIdAndIsDeletedFalseOrderBySemesterNumberAsc(String tenantId, String programId);
    boolean existsByProgramIdAndSemesterNumberAndIsDeletedFalse(String programId, Integer semesterNumber);
}
