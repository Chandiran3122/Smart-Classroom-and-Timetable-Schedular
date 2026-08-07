package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElectiveGroupRepository extends JpaRepository<ElectiveGroupEntity, String>, JpaSpecificationExecutor<ElectiveGroupEntity> {

    boolean existsByTenantIdAndCurriculumIdAndCodeAndIsDeletedFalse(String tenantId, String curriculumId, String code);

    Optional<ElectiveGroupEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);

    List<ElectiveGroupEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<ElectiveGroupEntity> findByCurriculumIdAndIsDeletedFalse(String curriculumId);

    List<ElectiveGroupEntity> findBySemesterIdAndIsDeletedFalse(String semesterId);
}
