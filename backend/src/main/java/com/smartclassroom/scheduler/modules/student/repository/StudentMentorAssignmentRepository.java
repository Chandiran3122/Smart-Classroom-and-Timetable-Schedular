package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.StudentMentorAssignmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentMentorAssignmentRepository extends JpaRepository<StudentMentorAssignmentEntity, String> {

    Optional<StudentMentorAssignmentEntity> findByStudentIdAndStatus(String studentId, String status);

    List<StudentMentorAssignmentEntity> findByFacultyIdAndStatus(String facultyId, String status);

    long countByFacultyIdAndStatus(String facultyId, String status);
}
