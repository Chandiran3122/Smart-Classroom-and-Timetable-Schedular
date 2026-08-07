package com.smartclassroom.scheduler.modules.admin.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "stored_files")
public class StoredFileEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "original_name", nullable = false)
    private String originalName;

    @Column(name = "content_type", nullable = false, length = 100)
    private String contentType;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @Column(name = "storage_type", nullable = false, length = 30)
    private String storageType = "LOCAL";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public StoredFileEntity() {
    }

    public StoredFileEntity(String id, String tenantId, String fileName, String originalName, String contentType, Long fileSize, String filePath, String storageType, LocalDateTime createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.fileName = fileName;
        this.originalName = originalName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.filePath = filePath;
        this.storageType = storageType != null ? storageType : "LOCAL";
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getStorageType() { return storageType; }
    public void setStorageType(String storageType) { this.storageType = storageType; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static StoredFileEntityBuilder builder() {
        return new StoredFileEntityBuilder();
    }

    public static class StoredFileEntityBuilder {
        private String id;
        private String tenantId;
        private String fileName;
        private String originalName;
        private String contentType;
        private Long fileSize;
        private String filePath;
        private String storageType = "LOCAL";
        private LocalDateTime createdAt;

        public StoredFileEntityBuilder id(String id) { this.id = id; return this; }
        public StoredFileEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public StoredFileEntityBuilder fileName(String fileName) { this.fileName = fileName; return this; }
        public StoredFileEntityBuilder originalName(String originalName) { this.originalName = originalName; return this; }
        public StoredFileEntityBuilder contentType(String contentType) { this.contentType = contentType; return this; }
        public StoredFileEntityBuilder fileSize(Long fileSize) { this.fileSize = fileSize; return this; }
        public StoredFileEntityBuilder filePath(String filePath) { this.filePath = filePath; return this; }
        public StoredFileEntityBuilder storageType(String storageType) { this.storageType = storageType; return this; }
        public StoredFileEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public StoredFileEntity build() {
            return new StoredFileEntity(id, tenantId, fileName, originalName, contentType, fileSize, filePath, storageType, createdAt);
        }
    }
}
