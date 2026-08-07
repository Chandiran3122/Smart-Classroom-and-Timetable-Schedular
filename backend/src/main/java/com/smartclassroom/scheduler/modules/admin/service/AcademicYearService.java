package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearResponse;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearUpdateRequest;

import java.util.List;

public interface AcademicYearService {
    AcademicYearResponse createAcademicYear(String tenantId, AcademicYearCreateRequest request);
    AcademicYearResponse updateAcademicYear(String id, AcademicYearUpdateRequest request);
    AcademicYearResponse setCurrentAcademicYear(String tenantId, String id);
    AcademicYearResponse getAcademicYearById(String id);
    List<AcademicYearResponse> getAllAcademicYears(String tenantId);
    AcademicYearResponse getCurrentAcademicYear(String tenantId);
    void deleteAcademicYear(String id);
}
