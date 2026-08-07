package com.smartclassroom.scheduler.modules.programcourse.service;

import com.smartclassroom.scheduler.modules.programcourse.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CourseService {
    CourseResponse createCourse(String tenantId, String currentUserId, CourseCreateRequest request);
    CourseResponse updateCourse(String id, String currentUserId, CourseUpdateRequest request);
    void softDeleteCourse(String id, String currentUserId);
    CourseResponse restoreCourse(String id, String currentUserId);
    CourseResponse activateCourse(String id, String currentUserId);
    CourseResponse deactivateCourse(String id, String currentUserId);
    CourseResponse archiveCourse(String id, String currentUserId);
    CourseResponse getCourseById(String id);
    CourseResponse getCourseByCode(String tenantId, String code);
    List<CourseResponse> getAllCourses(String tenantId);
    List<CourseResponse> getCoursesByProgram(String tenantId, String programId);
    List<CourseResponse> getCoursesByDepartment(String tenantId, String departmentId);
    Page<CourseResponse> searchCourses(String tenantId, CourseSearchRequest request);
}
