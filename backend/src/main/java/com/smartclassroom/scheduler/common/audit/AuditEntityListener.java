package com.smartclassroom.scheduler.common.audit;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Listener that applies audit timestamps to entities extending BaseEntity.
 */
@Component
public class AuditEntityListener {

    @PrePersist
    public void onCreate(Object entity) {
        if (entity instanceof BaseEntity baseEntity) {
            baseEntity.setCreatedAt(LocalDateTime.now());
            baseEntity.setUpdatedAt(LocalDateTime.now());
            if (baseEntity.getIsDeleted() == null) {
                baseEntity.setIsDeleted(false);
            }
        }
    }

    @PreUpdate
    public void onUpdate(Object entity) {
        if (entity instanceof BaseEntity baseEntity) {
            baseEntity.setUpdatedAt(LocalDateTime.now());
        }
    }
}
