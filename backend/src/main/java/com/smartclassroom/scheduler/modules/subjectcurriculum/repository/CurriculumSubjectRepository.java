package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumSubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CurriculumSubjectRepository extends JpaRepository<CurriculumSubjectEntity, String> {

    List<CurriculumSubjectEntity> findByCurriculumId(String curriculumId);

    List<CurriculumSubjectEntity> findByCurriculumIdAndSemesterId(String curriculumId, String semesterId);

    boolean existsByCurriculumIdAndSubjectId(String curriculumId, String subjectId);

    Optional<CurriculumSubjectEntity> findByCurriculumIdAndSubjectId(String curriculumId, String subjectId);

    void deleteByCurriculumIdAndSubjectId(String curriculumId, String subjectId);
}
