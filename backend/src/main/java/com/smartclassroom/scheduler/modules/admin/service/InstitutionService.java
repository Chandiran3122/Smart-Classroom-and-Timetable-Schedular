package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.InstitutionResponse;
import com.smartclassroom.scheduler.modules.admin.dto.InstitutionUpdateRequest;

import java.util.List;

public interface InstitutionService {
    InstitutionResponse getInstitution(String tenantId);
    List<InstitutionResponse> getAllInstitutions();
    InstitutionResponse updateInstitution(String tenantId, InstitutionUpdateRequest request);
    void deactivateInstitution(String tenantId);
}
