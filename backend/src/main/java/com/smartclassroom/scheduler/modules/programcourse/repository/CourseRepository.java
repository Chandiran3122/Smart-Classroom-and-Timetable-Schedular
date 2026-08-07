package com.smartclassroom.scheduler.modules.programcourse.repository;

import com.smartclassroom.scheduler.modules.programcourse.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("programCourseCourseRepository")
@org.springframework.context.annotation.Primary
public interface CourseRepository extends JpaRepository<CourseEntity, String>, JpaSpecificationExecutor<CourseEntity> {
    Optional<CourseEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    List<CourseEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<CourseEntity> findByTenantIdAndProgramIdAndIsDeletedFalse(String tenantId, String programId);
    List<CourseEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    long countByProgramIdAndIsDeletedFalse(String programId);
}
