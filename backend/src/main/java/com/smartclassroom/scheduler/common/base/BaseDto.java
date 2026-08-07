package com.smartclassroom.scheduler.common.base;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Base DTO transfer object interface containing standard audit response properties.
 */
@Data
public abstract class BaseDto implements Serializable {
    private String id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long version;
}
