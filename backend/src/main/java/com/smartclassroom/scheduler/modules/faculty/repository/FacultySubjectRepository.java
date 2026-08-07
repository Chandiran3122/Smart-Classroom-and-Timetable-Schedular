package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FacultySubjectRepository extends JpaRepository<FacultySubjectEntity, String> {

    List<FacultySubjectEntity> findByFacultyId(String facultyId);

    List<FacultySubjectEntity> findBySubjectId(String subjectId);

    Optional<FacultySubjectEntity> findByFacultyIdAndSubjectId(String facultyId, String subjectId);

    boolean existsByFacultyIdAndSubjectId(String facultyId, String subjectId);

    void deleteByFacultyIdAndSubjectId(String facultyId, String subjectId);
}
