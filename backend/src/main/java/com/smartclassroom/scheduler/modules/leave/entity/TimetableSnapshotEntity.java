package com.smartclassroom.scheduler.modules.leave.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "timetable_snapshots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimetableSnapshotEntity {

    @Id
    @Column(name = "id", length = 36, nullable = false)
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "timetable_id", nullable = false)
    private String timetableId;

    @Column(name = "snapshot_tag", nullable = false)
    private String snapshotTag;

    @Lob
    @Column(name = "serialized_entries", nullable = false, columnDefinition = "LONGTEXT")
    private String serializedEntries;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
