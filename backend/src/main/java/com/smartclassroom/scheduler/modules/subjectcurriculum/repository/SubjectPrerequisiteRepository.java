package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectPrerequisiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectPrerequisiteRepository extends JpaRepository<SubjectPrerequisiteEntity, String> {

    List<SubjectPrerequisiteEntity> findBySubjectId(String subjectId);

    List<SubjectPrerequisiteEntity> findByPrerequisiteSubjectId(String prerequisiteSubjectId);

    boolean existsBySubjectIdAndPrerequisiteSubjectId(String subjectId, String prerequisiteSubjectId);

    void deleteBySubjectIdAndPrerequisiteSubjectId(String subjectId, String prerequisiteSubjectId);

    List<SubjectPrerequisiteEntity> findByTenantId(String tenantId);
}
