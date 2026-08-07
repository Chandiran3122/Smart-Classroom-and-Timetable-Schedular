package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.StudentElectiveRegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentElectiveRegistrationRepository extends JpaRepository<StudentElectiveRegistrationEntity, String> {

    List<StudentElectiveRegistrationEntity> findByStudentId(String studentId);

    List<StudentElectiveRegistrationEntity> findByElectiveGroupId(String electiveGroupId);

    boolean existsByStudentIdAndElectiveGroupIdAndSubjectId(String studentId, String electiveGroupId, String subjectId);

    void deleteByStudentIdAndElectiveGroupIdAndSubjectId(String studentId, String electiveGroupId, String subjectId);
}
