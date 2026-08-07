package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.BuildingUpdateRequest;

import java.util.List;

public interface BuildingService {

    BuildingResponse createBuilding(String tenantId, String currentUserId, BuildingCreateRequest request);

    BuildingResponse updateBuilding(String id, String currentUserId, BuildingUpdateRequest request);

    void softDeleteBuilding(String id, String currentUserId);

    BuildingResponse restoreBuilding(String id, String currentUserId);

    BuildingResponse getBuildingById(String id);

    BuildingResponse getBuildingByCode(String tenantId, String code);

    List<BuildingResponse> getAllBuildings(String tenantId);
}
