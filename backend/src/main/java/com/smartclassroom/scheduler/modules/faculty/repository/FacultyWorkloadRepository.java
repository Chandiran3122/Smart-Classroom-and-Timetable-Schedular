package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FacultyWorkloadRepository extends JpaRepository<FacultyWorkloadEntity, String> {

    Optional<FacultyWorkloadEntity> findByFacultyId(String facultyId);

    List<FacultyWorkloadEntity> findByTenantIdAndIsOverloadedTrue(String tenantId);

    boolean existsByFacultyId(String facultyId);
}
