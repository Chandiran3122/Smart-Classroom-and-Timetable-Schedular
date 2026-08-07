package com.smartclassroom.scheduler.modules.student.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resource_download_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceDownloadHistoryEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "resource_id", nullable = false, length = 36)
    private String resourceId;

    @Column(name = "student_id", nullable = false, length = 36)
    private String studentId;

    @Column(name = "downloaded_at", nullable = false)
    @Builder.Default
    private LocalDateTime downloadedAt = LocalDateTime.now();

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
    }
}
