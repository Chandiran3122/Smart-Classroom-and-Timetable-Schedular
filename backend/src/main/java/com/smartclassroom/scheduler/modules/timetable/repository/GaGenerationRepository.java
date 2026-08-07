package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.GaGenerationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GaGenerationRepository extends JpaRepository<GaGenerationEntity, String> {

    List<GaGenerationEntity> findByJobIdOrderByGenerationNumberAsc(String jobId);
}
