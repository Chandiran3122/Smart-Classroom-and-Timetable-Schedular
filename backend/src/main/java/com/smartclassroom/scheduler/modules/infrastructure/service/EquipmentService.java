package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentConstraintModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentCreateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentResponse;
import com.smartclassroom.scheduler.modules.infrastructure.dto.EquipmentUpdateRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;

import java.util.List;

public interface EquipmentService {

    EquipmentResponse createEquipment(String tenantId, String currentUserId, EquipmentCreateRequest request);

    EquipmentResponse updateEquipment(String id, String currentUserId, EquipmentUpdateRequest request);

    void deleteEquipment(String id);

    EquipmentResponse getEquipmentById(String id);

    EquipmentResponse getEquipmentByAssetNumber(String tenantId, String assetNumber);

    List<EquipmentResponse> getAllEquipment(String tenantId);

    List<EquipmentResponse> getEquipmentByRoom(String roomId);

    List<EquipmentResponse> getEquipmentByCategory(String tenantId, EquipmentCategory category);

    EquipmentConstraintModel getEquipmentConstraintModel(String roomId);
}
