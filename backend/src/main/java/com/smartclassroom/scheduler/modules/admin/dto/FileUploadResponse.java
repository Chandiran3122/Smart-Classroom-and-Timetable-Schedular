package com.smartclassroom.scheduler.modules.admin.dto;

public class FileUploadResponse {
    private String fileId;
    private String fileName;
    private String originalName;
    private String fileUrl;
    private String contentType;
    private long fileSize;

    public FileUploadResponse() {
    }

    public FileUploadResponse(String fileId, String fileName, String originalName, String fileUrl, String contentType, long fileSize) {
        this.fileId = fileId;
        this.fileName = fileName;
        this.originalName = originalName;
        this.fileUrl = fileUrl;
        this.contentType = contentType;
        this.fileSize = fileSize;
    }

    public String getFileId() { return fileId; }
    public void setFileId(String fileId) { this.fileId = fileId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public long getFileSize() { return fileSize; }
    public void setFileSize(long fileSize) { this.fileSize = fileSize; }
}
