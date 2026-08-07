package com.smartclassroom.scheduler.modules.timetable.conflict.service;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairRequestDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;

public interface ConflictRepairService {

    RepairResponseDto executeRepair(RepairRequestDto request);

    RepairResponseDto autoRepairAll(String timetableId);
}
