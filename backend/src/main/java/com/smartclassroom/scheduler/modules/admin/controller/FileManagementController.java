package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.FileUploadResponse;
import com.smartclassroom.scheduler.modules.admin.service.FileStorageService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin/files")
@Tag(name = "File Management", description = "Endpoints for logo upload, documents, and secure media storage")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class FileManagementController {

    private final FileStorageService fileStorageService;

    public FileManagementController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload image or document file")
    public ResponseEntity<ApiResponse<FileUploadResponse>> uploadFile(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam("file") MultipartFile file) {
        FileUploadResponse response = fileStorageService.storeFile(userDetails.getTenantId(), file);
        return ResponseEntity.ok(ApiResponse.success(response, "File uploaded successfully", null));
    }
}
