package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyWorkloadResponse;

import java.util.List;

public interface WorkloadService {

    FacultyWorkloadResponse getWorkloadByFaculty(String facultyId);

    FacultyWorkloadResponse updateWeeklyHoursBreakdown(String facultyId, String currentUserId, Integer lecture, Integer lab, Integer tutorial, Integer admin, Integer research, Integer mentoring);

    FacultyWorkloadResponse setWorkloadBounds(String facultyId, String currentUserId, Integer minWeeklyHours, Integer maxWeeklyHours);

    List<FacultyWorkloadResponse> getOverloadedFaculty(String tenantId);
}
