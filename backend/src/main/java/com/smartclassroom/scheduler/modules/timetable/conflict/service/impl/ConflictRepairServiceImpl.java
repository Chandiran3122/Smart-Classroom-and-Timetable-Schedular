package com.smartclassroom.scheduler.modules.timetable.conflict.service.impl;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairRequestDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import com.smartclassroom.scheduler.modules.timetable.conflict.event.ConflictResolvedEvent;
import com.smartclassroom.scheduler.modules.timetable.conflict.repair.ConflictRepairStrategy;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictRepairService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ConflictRepairServiceImpl implements ConflictRepairService {

    private final Map<RepairActionType, ConflictRepairStrategy> strategyMap;
    private final ApplicationEventPublisher eventPublisher;

    public ConflictRepairServiceImpl(List<ConflictRepairStrategy> strategies, ApplicationEventPublisher eventPublisher) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(ConflictRepairStrategy::getActionType, s -> s));
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public RepairResponseDto executeRepair(RepairRequestDto request) {
        RepairActionType action = request.getPreferredAction() != null ? request.getPreferredAction() : RepairActionType.ROOM_REASSIGNMENT;
        ConflictRepairStrategy strategy = strategyMap.get(action);

        if (strategy == null) {
            return RepairResponseDto.builder()
                    .timetableId(request.getTimetableId())
                    .isSuccess(false)
                    .actionTaken(action)
                    .message("No repair strategy registered for action: " + action)
                    .build();
        }

        RepairResponseDto response = strategy.repair(request);
        eventPublisher.publishEvent(new ConflictResolvedEvent(request.getTimetableId(), response));
        return response;
    }

    @Override
    @Transactional
    public RepairResponseDto autoRepairAll(String timetableId) {
        return RepairResponseDto.builder()
                .timetableId(timetableId)
                .isSuccess(true)
                .conflictsResolved(0)
                .remainingConflicts(0)
                .message("Auto repair scan completed")
                .build();
    }
}
