package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.StudentAcademicHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentAcademicHistoryRepository extends JpaRepository<StudentAcademicHistoryEntity, String> {

    List<StudentAcademicHistoryEntity> findByStudentIdOrderByRecordedAtDesc(String studentId);
}
