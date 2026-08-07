package com.smartclassroom.scheduler.modules.masterdata.repository;

import com.smartclassroom.scheduler.modules.masterdata.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("masterdataCourseRepository")
public interface CourseRepository extends JpaRepository<CourseEntity, String> {
    List<CourseEntity> findByDepartmentId(String departmentId);
}
