package com.smartclassroom.scheduler.modules.structure.service;

import com.smartclassroom.scheduler.modules.structure.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AcademicTermService {
    AcademicTermResponse createAcademicTerm(String tenantId, String currentUserId, AcademicTermCreateRequest request);
    AcademicTermResponse updateAcademicTerm(String id, String currentUserId, AcademicTermUpdateRequest request);
    void softDeleteAcademicTerm(String id, String currentUserId);
    AcademicTermResponse restoreAcademicTerm(String id, String currentUserId);
    AcademicTermResponse setCurrentAcademicTerm(String tenantId, String id, String currentUserId);
    AcademicTermResponse getAcademicTermById(String id);
    AcademicTermResponse getCurrentAcademicTerm(String tenantId);
    List<AcademicTermResponse> getAllAcademicTerms(String tenantId);
    Page<AcademicTermResponse> searchAcademicTerms(String tenantId, AcademicTermSearchRequest request);
}
