package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.ResourceDownloadHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceDownloadHistoryRepository extends JpaRepository<ResourceDownloadHistoryEntity, String> {

    List<ResourceDownloadHistoryEntity> findByStudentId(String studentId);
}
