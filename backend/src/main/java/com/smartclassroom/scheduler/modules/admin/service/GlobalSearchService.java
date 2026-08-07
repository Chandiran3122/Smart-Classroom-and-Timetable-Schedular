package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.GlobalSearchResultDto;

import java.util.List;

public interface GlobalSearchService {
    List<GlobalSearchResultDto> search(String tenantId, String query);
}
