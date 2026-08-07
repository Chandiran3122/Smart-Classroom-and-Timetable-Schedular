package com.smartclassroom.scheduler.service.conflict;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairRequestDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import com.smartclassroom.scheduler.modules.timetable.conflict.repair.RoomReassignmentRepairStrategy;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictRepairService;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.impl.ConflictRepairServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConflictRepairServiceTest {

    @Mock private TimetableEntryRepository entryRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    private ConflictRepairService repairService;

    @BeforeEach
    void setUp() {
        RoomReassignmentRepairStrategy roomStrategy = new RoomReassignmentRepairStrategy(entryRepository);
        repairService = new ConflictRepairServiceImpl(List.of(roomStrategy), eventPublisher);
    }

    @Test
    @DisplayName("Should execute room reassignment repair successfully")
    void executeRepair_RoomReassignment_Success() {
        TimetableEntryEntity entry = TimetableEntryEntity.builder().id("e1").roomId("R1").build();
        when(entryRepository.findById("e1")).thenReturn(Optional.of(entry));

        RepairRequestDto req = RepairRequestDto.builder()
                .timetableId("tt-1")
                .preferredAction(RepairActionType.ROOM_REASSIGNMENT)
                .targetEntryId("e1")
                .replacementRoomId("R2")
                .build();

        RepairResponseDto response = repairService.executeRepair(req);

        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("R2", entry.getRoomId());
    }
}
