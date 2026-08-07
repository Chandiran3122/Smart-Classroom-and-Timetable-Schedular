package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.dto.TimetableEntryResponse;
import com.smartclassroom.scheduler.modules.timetable.dto.TimetableResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.EntryType;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.FitnessReportResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.TimetableGenerationResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.event.TimetablePublishedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.service.TimetableGenerationService;
import com.smartclassroom.scheduler.modules.timetable.mapper.TimetableMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TimetableGenerationServiceImpl implements TimetableGenerationService {

    private final TimetableRepository timetableRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimetableMapper timetableMapper;
    private final ApplicationEventPublisher eventPublisher;

    public TimetableGenerationServiceImpl(TimetableRepository timetableRepository,
                                         TimetableEntryRepository entryRepository,
                                         TimetableMapper timetableMapper,
                                         ApplicationEventPublisher eventPublisher) {
        this.timetableRepository = timetableRepository;
        this.entryRepository = entryRepository;
        this.timetableMapper = timetableMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public TimetableGenerationResponse generateAndPublishTimetable(String timetableId, Chromosome bestChromosome, SchedulingContext context, String userId) {
        TimetableEntity timetable = timetableRepository.findById(timetableId)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable not found: " + timetableId));

        // 1. Clear existing entries
        entryRepository.deleteByTimetableId(timetableId);

        // 2. Convert genes to TimetableEntryEntities
        List<TimetableEntryEntity> newEntries = new ArrayList<>();
        for (Gene gene : bestChromosome.getGenes()) {
            TimetableEntryEntity entry = TimetableEntryEntity.builder()
                    .tenantId(context.getTenantId())
                    .timetableId(timetableId)
                    .dayOfWeek(gene.getDayOfWeek())
                    .timeSlotId(gene.getTimeSlotId())
                    .subjectId(gene.getSubjectId())
                    .facultyId(gene.getFacultyId())
                    .sectionId(gene.getSectionId())
                    .batchId(gene.getBatchId())
                    .roomId(gene.isLabSession() ? null : gene.getRoomId())
                    .laboratoryId(gene.isLabSession() ? gene.getRoomId() : null)
                    .durationMinutes(60)
                    .entryType(gene.isLabSession() ? EntryType.LAB : EntryType.LECTURE)
                    .priority(1)
                    .createdBy(userId)
                    .updatedBy(userId)
                    .build();
            newEntries.add(entry);
        }

        entryRepository.saveAll(newEntries);

        // 3. Update Timetable status to VALIDATED / PUBLISHED
        timetable.setStatus(bestChromosome.isFeasible() ? TimetableStatus.VALIDATED : TimetableStatus.DRAFT);
        timetable.setGenerationDate(LocalDateTime.now());
        timetable.setGeneratedBy(userId);
        timetable.setUpdatedBy(userId);
        TimetableEntity savedTimetable = timetableRepository.save(timetable);

        // 4. Construct Response DTO
        TimetableResponse ttDto = timetableMapper.toDto(savedTimetable);
        List<TimetableEntryResponse> entryDtos = newEntries.stream().map(e -> {
            TimetableEntryResponse r = new TimetableEntryResponse();
            r.setId(e.getId());
            r.setTimetableId(e.getTimetableId());
            r.setDayOfWeek(e.getDayOfWeek());
            r.setTimeSlotId(e.getTimeSlotId());
            r.setSubjectId(e.getSubjectId());
            r.setFacultyId(e.getFacultyId());
            r.setSectionId(e.getSectionId());
            r.setRoomId(e.getRoomId());
            r.setLaboratoryId(e.getLaboratoryId());
            r.setEntryType(e.getEntryType());
            return r;
        }).toList();

        FitnessReportResponse fitReport = FitnessReportResponse.builder()
                .chromosomeId(bestChromosome.getChromosomeId())
                .overallFitnessScore(bestChromosome.getFitness())
                .hardPenaltyScore(bestChromosome.getHardViolations() * 10000)
                .softPenaltyScore(bestChromosome.getSoftPenalty())
                .isFeasible(bestChromosome.isFeasible())
                .build();

        TimetableGenerationResponse response = TimetableGenerationResponse.builder()
                .timetable(ttDto)
                .entries(entryDtos)
                .fitnessReport(fitReport)
                .statusMessage(bestChromosome.isFeasible() ? "Timetable successfully generated and validated" : "Timetable generated with remaining hard violations")
                .build();

        eventPublisher.publishEvent(new TimetablePublishedEvent(this, timetableId, response));
        return response;
    }
}
