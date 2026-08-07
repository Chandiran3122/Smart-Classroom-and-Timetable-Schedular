package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.SubjectRoomRequirementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubjectRoomRequirementRepository extends JpaRepository<SubjectRoomRequirementEntity, String> {

    Optional<SubjectRoomRequirementEntity> findByTenantIdAndSubjectId(String tenantId, String subjectId);

    boolean existsByTenantIdAndSubjectId(String tenantId, String subjectId);
}
