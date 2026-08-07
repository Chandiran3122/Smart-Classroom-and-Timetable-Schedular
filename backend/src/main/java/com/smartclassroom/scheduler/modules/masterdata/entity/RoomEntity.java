package com.smartclassroom.scheduler.modules.masterdata.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity(name = "MasterdataRoomEntity")
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "building_id", nullable = false, length = 36)
    private String buildingId;

    @Column(name = "room_number", nullable = false, length = 50)
    private String roomNumber;

    @Column(nullable = false)
    private Integer capacity;

    @Builder.Default
    @Column(name = "room_type", nullable = false, length = 50)
    private String roomType = "LECTURE_HALL"; // LECTURE_HALL, LABORATORY, SEMINAR_HALL, AUDITORIUM

    @Builder.Default
    @Column(name = "has_projector", nullable = false)
    private Boolean hasProjector = true;

    @Column(name = "equipment_tags_json", columnDefinition = "JSON")
    private String equipmentTagsJson;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
    }
}
