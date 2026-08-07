package com.smartclassroom.scheduler.modules.timetable.conflict.repair;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairRequestDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;

public interface ConflictRepairStrategy {

    RepairActionType getActionType();

    RepairResponseDto repair(RepairRequestDto request);
}
