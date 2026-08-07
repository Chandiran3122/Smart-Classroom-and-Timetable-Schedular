package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentGroupMatrix {

    private String groupId;
    private String groupType; // SECTION or BATCH
    private int size;
    private List<String> studentIds;
}
