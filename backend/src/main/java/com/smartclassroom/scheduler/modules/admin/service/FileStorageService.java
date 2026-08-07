package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    FileUploadResponse storeFile(String tenantId, MultipartFile file);
}
