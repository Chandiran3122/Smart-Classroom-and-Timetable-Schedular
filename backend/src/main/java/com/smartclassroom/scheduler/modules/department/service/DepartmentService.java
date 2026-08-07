package com.smartclassroom.scheduler.modules.department.service;

import com.smartclassroom.scheduler.modules.department.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DepartmentService {
    DepartmentResponse createDepartment(String tenantId, String currentUserId, DepartmentCreateRequest request);
    DepartmentResponse updateDepartment(String id, String currentUserId, DepartmentUpdateRequest request);
    void softDeleteDepartment(String id, String currentUserId);
    DepartmentResponse restoreDepartment(String id, String currentUserId);
    DepartmentResponse activateDepartment(String id, String currentUserId);
    DepartmentResponse deactivateDepartment(String id, String currentUserId);
    DepartmentResponse archiveDepartment(String id, String currentUserId);
    DepartmentResponse getDepartmentById(String id);
    DepartmentResponse getDepartmentByCode(String tenantId, String code);
    List<DepartmentResponse> getAllDepartments(String tenantId);
    Page<DepartmentResponse> searchDepartments(String tenantId, DepartmentSearchRequest request);
}
