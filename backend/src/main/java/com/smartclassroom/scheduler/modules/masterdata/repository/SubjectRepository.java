package com.smartclassroom.scheduler.modules.masterdata.repository;

import com.smartclassroom.scheduler.modules.masterdata.entity.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("masterdataSubjectRepository")
public interface SubjectRepository extends JpaRepository<SubjectEntity, String> {
    List<SubjectEntity> findByCourseId(String courseId);
    List<SubjectEntity> findBySubjectType(String subjectType);
}
