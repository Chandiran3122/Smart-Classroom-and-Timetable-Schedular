package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.AnnouncementReadStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnnouncementReadStatusRepository extends JpaRepository<AnnouncementReadStatusEntity, String> {

    Optional<AnnouncementReadStatusEntity> findByTenantIdAndAnnouncementIdAndStudentId(
            String tenantId, String announcementId, String studentId
    );

    List<AnnouncementReadStatusEntity> findByStudentId(String studentId);
}
