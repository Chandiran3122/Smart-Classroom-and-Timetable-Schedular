package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.LearningResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearningResourceRepository extends JpaRepository<LearningResourceEntity, String> {

    List<LearningResourceEntity> findBySubjectIdAndIsDeletedFalse(String subjectId);

    List<LearningResourceEntity> findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(String tenantId, String title);
}
