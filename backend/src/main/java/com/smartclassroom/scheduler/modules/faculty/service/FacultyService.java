package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import org.springframework.data.domain.Page;

import java.util.List;

public interface FacultyService {

    FacultyResponse createFaculty(String tenantId, String currentUserId, FacultyCreateRequest request);

    FacultyResponse updateFaculty(String id, String currentUserId, FacultyUpdateRequest request);

    void softDeleteFaculty(String id, String currentUserId);

    FacultyResponse restoreFaculty(String id, String currentUserId);

    FacultyResponse updateStatus(String id, String currentUserId, EmploymentStatus status);

    FacultyResponse getFacultyById(String id);

    FacultyResponse getFacultyByEmployeeCode(String tenantId, String employeeCode);

    FacultyResponse getFacultyByEmail(String tenantId, String email);

    List<FacultyResponse> getAllFaculty(String tenantId);

    List<FacultyResponse> getFacultyByDepartment(String tenantId, String departmentId);

    Page<FacultyResponse> searchFaculty(String tenantId, FacultySearchRequest request);

    // AI Scheduling Matrix Exporters (Section 21)
    FacultyConstraintModel getFacultyConstraintModel(String facultyId);

    TeachingEligibilityModel getTeachingEligibilityModel(String facultyId);
}
