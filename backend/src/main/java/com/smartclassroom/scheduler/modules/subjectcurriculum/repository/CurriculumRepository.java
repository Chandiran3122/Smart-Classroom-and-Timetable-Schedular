package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CurriculumRepository extends JpaRepository<CurriculumEntity, String>, JpaSpecificationExecutor<CurriculumEntity> {

    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);

    Optional<CurriculumEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);

    List<CurriculumEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<CurriculumEntity> findByTenantIdAndProgramIdAndIsDeletedFalse(String tenantId, String programId);
}
