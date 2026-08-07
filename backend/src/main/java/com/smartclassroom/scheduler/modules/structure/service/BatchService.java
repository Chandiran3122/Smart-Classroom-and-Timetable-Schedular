package com.smartclassroom.scheduler.modules.structure.service;

import com.smartclassroom.scheduler.modules.structure.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BatchService {
    BatchResponse createBatch(String tenantId, String currentUserId, BatchCreateRequest request);
    BatchResponse updateBatch(String id, String currentUserId, BatchUpdateRequest request);
    void softDeleteBatch(String id, String currentUserId);
    BatchResponse restoreBatch(String id, String currentUserId);
    BatchResponse getBatchById(String id);
    BatchResponse getBatchByCode(String tenantId, String code);
    List<BatchResponse> getAllBatches(String tenantId);
    List<BatchResponse> getBatchesByProgram(String tenantId, String programId);
    Page<BatchResponse> searchBatches(String tenantId, BatchSearchRequest request);
}
