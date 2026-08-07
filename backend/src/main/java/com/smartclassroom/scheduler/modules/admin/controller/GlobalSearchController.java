package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.GlobalSearchResultDto;
import com.smartclassroom.scheduler.modules.admin.service.GlobalSearchService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/search")
@Tag(name = "Global Search", description = "Endpoints for multi-entity cross searching across institution records")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class GlobalSearchController {

    private final GlobalSearchService globalSearchService;

    public GlobalSearchController(GlobalSearchService globalSearchService) {
        this.globalSearchService = globalSearchService;
    }

    @GetMapping
    @Operation(summary = "Perform global search across users, roles, academic years, and holidays")
    public ResponseEntity<ApiResponse<List<GlobalSearchResultDto>>> search(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam String query) {
        List<GlobalSearchResultDto> response = globalSearchService.search(userDetails.getTenantId(), query);
        return ResponseEntity.ok(ApiResponse.success(response, "Global search completed", null));
    }
}
