package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyPreferenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FacultyPreferenceRepository extends JpaRepository<FacultyPreferenceEntity, String> {

    Optional<FacultyPreferenceEntity> findByFacultyId(String facultyId);

    boolean existsByFacultyId(String facultyId);

    void deleteByFacultyId(String facultyId);
}
