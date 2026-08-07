package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.AnnouncementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("studentAnnouncementRepository")
@org.springframework.context.annotation.Primary
public interface AnnouncementRepository extends JpaRepository<AnnouncementEntity, String> {

    @Query("SELECT a FROM AnnouncementEntity a WHERE a.tenantId = :tenantId AND a.isDeleted = false AND (" +
           "a.announcementType = 'UNIVERSITY' OR " +
           "(a.announcementType = 'DEPARTMENT' AND a.targetDepartmentId = :deptId) OR " +
           "(a.announcementType = 'CLASS' AND a.targetSectionId = :sectId) OR " +
           "(a.announcementType = 'FACULTY' AND a.facultyId = :facId)) " +
           "ORDER BY a.isPinned DESC, a.createdAt DESC")
    List<AnnouncementEntity> findTargetAnnouncements(
            @Param("tenantId") String tenantId,
            @Param("deptId") String deptId,
            @Param("sectId") String sectId,
            @Param("facId") String facId
    );

    List<AnnouncementEntity> findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(String tenantId, String title);
}
