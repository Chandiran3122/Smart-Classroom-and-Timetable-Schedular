package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, String>, JpaSpecificationExecutor<StudentEntity> {

    Optional<StudentEntity> findByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse(String tenantId, String regNumber);

    Optional<StudentEntity> findByTenantIdAndRollNumberAndIsDeletedFalse(String tenantId, String rollNumber);

    Optional<StudentEntity> findByTenantIdAndAdmissionNumberAndIsDeletedFalse(String tenantId, String admissionNumber);

    Optional<StudentEntity> findByTenantIdAndEmailAndIsDeletedFalse(String tenantId, String email);

    boolean existsByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse(String tenantId, String regNumber);

    boolean existsByTenantIdAndRollNumberAndIsDeletedFalse(String tenantId, String rollNumber);

    boolean existsByTenantIdAndAdmissionNumberAndIsDeletedFalse(String tenantId, String admissionNumber);

    boolean existsByTenantIdAndEmailAndIsDeletedFalse(String tenantId, String email);

    List<StudentEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<StudentEntity> findByTenantIdAndSectionIdAndIsDeletedFalse(String tenantId, String sectionId);

    List<StudentEntity> findByTenantIdAndBatchIdAndIsDeletedFalse(String tenantId, String batchId);

    List<StudentEntity> findByTenantIdAndCurrentStatusAndIsDeletedFalse(String tenantId, StudentStatus currentStatus);

    long countBySectionIdAndIsDeletedFalse(String sectionId);

    long countByBatchIdAndIsDeletedFalse(String batchId);
}
