package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyQualificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacultyQualificationRepository extends JpaRepository<FacultyQualificationEntity, String> {

    List<FacultyQualificationEntity> findByFacultyId(String facultyId);

    List<FacultyQualificationEntity> findByTenantIdAndFacultyId(String tenantId, String facultyId);

    void deleteByFacultyId(String facultyId);
}
