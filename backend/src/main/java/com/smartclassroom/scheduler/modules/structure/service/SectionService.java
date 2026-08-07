package com.smartclassroom.scheduler.modules.structure.service;

import com.smartclassroom.scheduler.modules.structure.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SectionService {
    SectionResponse createSection(String tenantId, String currentUserId, SectionCreateRequest request);
    SectionResponse updateSection(String id, String currentUserId, SectionUpdateRequest request);
    void softDeleteSection(String id, String currentUserId);
    SectionResponse restoreSection(String id, String currentUserId);
    SectionResponse getSectionById(String id);
    SectionResponse getSectionByCode(String tenantId, String code);
    List<SectionResponse> getAllSections(String tenantId);
    List<SectionResponse> getSectionsBySemester(String tenantId, String semesterId);
    Page<SectionResponse> searchSections(String tenantId, SectionSearchRequest request);
}
