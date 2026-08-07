package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("subjectCurriculumSubjectRepository")
@org.springframework.context.annotation.Primary
public interface SubjectRepository extends JpaRepository<SubjectEntity, String>, JpaSpecificationExecutor<SubjectEntity> {

    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);

    Optional<SubjectEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);

    List<SubjectEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<SubjectEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);

    List<SubjectEntity> findByTenantIdAndProgramIdAndIsDeletedFalse(String tenantId, String programId);
}
