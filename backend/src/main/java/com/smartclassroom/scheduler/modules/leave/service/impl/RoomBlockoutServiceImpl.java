package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.RoomMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.RoomBlockoutResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.RoomBlockoutEntity;
import com.smartclassroom.scheduler.modules.leave.repository.RoomBlockoutRepository;
import com.smartclassroom.scheduler.modules.leave.service.RoomBlockoutService;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RoomBlockoutServiceImpl implements RoomBlockoutService {

    private final RoomBlockoutRepository blockoutRepository;
    private final RoomRepository roomRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final TimetableEntryRepository entryRepository;
    private final RoomMapper roomMapper;

    public RoomBlockoutServiceImpl(RoomBlockoutRepository blockoutRepository,
                                   RoomRepository roomRepository,
                                   TimeSlotRepository timeSlotRepository,
                                   TimetableEntryRepository entryRepository,
                                   RoomMapper roomMapper) {
        this.blockoutRepository = blockoutRepository;
        this.roomRepository = roomRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.entryRepository = entryRepository;
        this.roomMapper = roomMapper;
    }

    @Override
    @Transactional
    public RoomBlockoutResponseDto createBlockout(String tenantId, String userId, RoomBlockoutRequestDto request) {
        RoomBlockoutEntity entity = RoomBlockoutEntity.builder()
                .tenantId(tenantId)
                .roomId(request.getRoomId())
                .laboratoryId(request.getLaboratoryId())
                .blockoutReason(request.getBlockoutReason())
                .startDateTime(request.getStartDateTime())
                .endDateTime(request.getEndDateTime())
                .description(request.getDescription())
                .isActive(true)
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        RoomBlockoutEntity saved = blockoutRepository.save(entity);
        return mapToDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomBlockoutResponseDto> getActiveBlockouts(String tenantId) {
        return blockoutRepository.findByTenantIdAndIsActiveTrue(tenantId).stream().map(this::mapToDto).toList();
    }

    @Override
    @Transactional
    public void cancelBlockout(String blockoutId) {
        RoomBlockoutEntity entity = blockoutRepository.findById(blockoutId)
                .orElseThrow(() -> new ResourceNotFoundException("Blockout not found: " + blockoutId));
        entity.setIsActive(false);
        blockoutRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> suggestAlternativeRooms(String tenantId, String roomId, LocalDate date, String timeSlotId) {
        RoomEntity originalRoom = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + roomId));

        TimeSlotEntity timeSlot = timeSlotRepository.findById(timeSlotId)
                .orElseThrow(() -> new ResourceNotFoundException("TimeSlot not found: " + timeSlotId));

        DayOfWeek dayOfWeek = date.getDayOfWeek();
        LocalDateTime slotStart = LocalDateTime.of(date, timeSlot.getStartTime());
        LocalDateTime slotEnd = LocalDateTime.of(date, timeSlot.getEndTime());

        List<RoomEntity> allRooms = roomRepository.findByTenantIdAndRoomTypeAndIsDeletedFalse(tenantId, originalRoom.getRoomType());
        List<RoomEntity> eligibleRooms = new ArrayList<>();

        for (RoomEntity room : allRooms) {
            if (room.getId().equals(roomId)) {
                continue; // Skip original room
            }

            // Capacity Check
            if (room.getCapacity() < originalRoom.getCapacity()) {
                continue; // Must fit the students
            }

            // Timetable entries check: check if room is booked in base timetable for this slot and day of week
            List<TimetableEntryEntity> scheduled = entryRepository.findByRoomIdAndDayOfWeekAndTimeSlotId(room.getId(), dayOfWeek, timeSlotId);
            if (!scheduled.isEmpty()) {
                continue; // Room is already scheduled in this slot
            }

            // Room blockouts check: check if room has any active blockouts overlapping the slot duration on this date
            List<RoomBlockoutEntity> activeBlockouts = blockoutRepository.findByTenantIdAndIsActiveTrue(tenantId);
            boolean isBlocked = activeBlockouts.stream().anyMatch(b -> 
                room.getId().equals(b.getRoomId()) &&
                b.getStartDateTime().isBefore(slotEnd) &&
                b.getEndDateTime().isAfter(slotStart)
            );

            if (isBlocked) {
                continue; // Room is blocked for maintenance or another event
            }

            eligibleRooms.add(room);
        }

        return roomMapper.toDtoList(eligibleRooms);
    }

    private RoomBlockoutResponseDto mapToDto(RoomBlockoutEntity entity) {
        return RoomBlockoutResponseDto.builder()
                .id(entity.getId())
                .tenantId(entity.getTenantId())
                .roomId(entity.getRoomId())
                .laboratoryId(entity.getLaboratoryId())
                .blockoutReason(entity.getBlockoutReason())
                .startDateTime(entity.getStartDateTime())
                .endDateTime(entity.getEndDateTime())
                .description(entity.getDescription())
                .isActive(entity.getIsActive())
                .build();
    }
}
