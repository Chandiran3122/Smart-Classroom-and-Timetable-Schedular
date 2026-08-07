package com.smartclassroom.scheduler.modules.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatchAllocationRequest {

    @NotBlank(message = "Batch ID is mandatory")
    private String batchId;

    private String remarks;
}
