package com.smartclassroom.scheduler.modules.structure.service;

import com.smartclassroom.scheduler.modules.structure.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SemesterService {
    SemesterResponse createSemester(String tenantId, String currentUserId, SemesterCreateRequest request);
    SemesterResponse updateSemester(String id, String currentUserId, SemesterUpdateRequest request);
    void softDeleteSemester(String id, String currentUserId);
    SemesterResponse restoreSemester(String id, String currentUserId);
    SemesterResponse activateSemester(String id, String currentUserId);
    SemesterResponse deactivateSemester(String id, String currentUserId);
    SemesterResponse getSemesterById(String id);
    List<SemesterResponse> getAllSemesters(String tenantId);
    List<SemesterResponse> getSemestersByProgram(String tenantId, String programId);
    Page<SemesterResponse> searchSemesters(String tenantId, SemesterSearchRequest request);
}
