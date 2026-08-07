package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.StudentEnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollmentEntity, String> {

    List<StudentEnrollmentEntity> findByStudentId(String studentId);

    Optional<StudentEnrollmentEntity> findByStudentIdAndSemesterId(String studentId, String semesterId);

    List<StudentEnrollmentEntity> findBySemesterId(String semesterId);

    List<StudentEnrollmentEntity> findBySectionId(String sectionId);
}
