package com.smartclassroom.scheduler.modules.programcourse.service;

import com.smartclassroom.scheduler.modules.programcourse.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProgramService {
    ProgramResponse createProgram(String tenantId, String currentUserId, ProgramCreateRequest request);
    ProgramResponse updateProgram(String id, String currentUserId, ProgramUpdateRequest request);
    void softDeleteProgram(String id, String currentUserId);
    ProgramResponse restoreProgram(String id, String currentUserId);
    ProgramResponse activateProgram(String id, String currentUserId);
    ProgramResponse deactivateProgram(String id, String currentUserId);
    ProgramResponse archiveProgram(String id, String currentUserId);
    ProgramResponse getProgramById(String id);
    ProgramResponse getProgramByCode(String tenantId, String code);
    List<ProgramResponse> getAllPrograms(String tenantId);
    List<ProgramResponse> getProgramsByDepartment(String tenantId, String departmentId);
    Page<ProgramResponse> searchPrograms(String tenantId, ProgramSearchRequest request);
}
