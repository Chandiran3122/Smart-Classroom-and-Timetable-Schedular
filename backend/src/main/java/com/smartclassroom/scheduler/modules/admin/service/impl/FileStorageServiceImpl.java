package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.admin.dto.FileUploadResponse;
import com.smartclassroom.scheduler.modules.admin.entity.StoredFileEntity;
import com.smartclassroom.scheduler.modules.admin.repository.StoredFileRepository;
import com.smartclassroom.scheduler.modules.admin.service.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final StoredFileRepository storedFileRepository;

    public FileStorageServiceImpl(StoredFileRepository storedFileRepository) {
        this.storedFileRepository = storedFileRepository;
    }

    @Override
    @Transactional
    public FileUploadResponse storeFile(String tenantId, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File must not be empty");
        }

        String originalName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "file";
        String extension = originalName.contains(".") ? originalName.substring(originalName.lastIndexOf(".")) : "";
        String generatedName = UUID.randomUUID().toString() + extension;
        String simulatedPath = "/uploads/" + tenantId + "/" + generatedName;

        StoredFileEntity entity = StoredFileEntity.builder()
                .tenantId(tenantId)
                .fileName(generatedName)
                .originalName(originalName)
                .contentType(file.getContentType() != null ? file.getContentType() : "application/octet-stream")
                .fileSize(file.getSize())
                .filePath(simulatedPath)
                .storageType("LOCAL")
                .build();

        StoredFileEntity saved = storedFileRepository.save(entity);

        return new FileUploadResponse(
                saved.getId(),
                saved.getFileName(),
                saved.getOriginalName(),
                saved.getFilePath(),
                saved.getContentType(),
                saved.getFileSize()
        );
    }
}
