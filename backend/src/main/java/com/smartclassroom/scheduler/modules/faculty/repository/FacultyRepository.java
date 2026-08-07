package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FacultyRepository extends JpaRepository<FacultyEntity, String>, JpaSpecificationExecutor<FacultyEntity> {

    Optional<FacultyEntity> findByTenantIdAndEmployeeCodeAndIsDeletedFalse(String tenantId, String employeeCode);

    Optional<FacultyEntity> findByTenantIdAndEmailAndIsDeletedFalse(String tenantId, String email);

    boolean existsByTenantIdAndEmployeeCodeAndIsDeletedFalse(String tenantId, String employeeCode);

    boolean existsByTenantIdAndEmailAndIsDeletedFalse(String tenantId, String email);

    List<FacultyEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<FacultyEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);

    List<FacultyEntity> findByTenantIdAndEmploymentStatusAndIsDeletedFalse(String tenantId, EmploymentStatus employmentStatus);
}
