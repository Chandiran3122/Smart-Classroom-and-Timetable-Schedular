package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryAvailabilityMatrix;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.LaboratoryUpdateRequest;

import java.util.List;

public interface LaboratoryService {

    LaboratoryResponse createLaboratory(String tenantId, String currentUserId, LaboratoryCreateRequest request);

    LaboratoryResponse updateLaboratory(String id, String currentUserId, LaboratoryUpdateRequest request);

    void softDeleteLaboratory(String id, String currentUserId);

    LaboratoryResponse restoreLaboratory(String id, String currentUserId);

    LaboratoryResponse getLaboratoryById(String id);

    LaboratoryResponse getLaboratoryByCode(String tenantId, String code);

    List<LaboratoryResponse> getAllLaboratories(String tenantId);

    List<LaboratoryResponse> getLaboratoriesByDepartment(String tenantId, String departmentId);

    LaboratoryAvailabilityMatrix getLaboratoryAvailabilityMatrix(String labId);
}
