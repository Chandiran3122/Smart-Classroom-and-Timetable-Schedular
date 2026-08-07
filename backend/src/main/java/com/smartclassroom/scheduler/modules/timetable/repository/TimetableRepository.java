package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TimetableRepository extends JpaRepository<TimetableEntity, String>, JpaSpecificationExecutor<TimetableEntity> {

    List<TimetableEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<TimetableEntity> findByTenantIdAndSemesterIdAndIsDeletedFalse(String tenantId, String semesterId);

    List<TimetableEntity> findByTenantIdAndSectionIdAndIsDeletedFalse(String tenantId, String sectionId);

    List<TimetableEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);

    List<TimetableEntity> findByTenantIdAndStatusAndIsDeletedFalse(String tenantId, TimetableStatus status);

    Optional<TimetableEntity> findTopByTenantIdAndSemesterIdAndSectionIdAndIsDeletedFalseOrderByVersionNumberDesc(
            String tenantId, String semesterId, String sectionId);
}
