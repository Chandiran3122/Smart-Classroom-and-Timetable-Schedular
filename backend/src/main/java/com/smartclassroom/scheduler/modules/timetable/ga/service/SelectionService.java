package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.SelectionStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;

import java.util.List;

public interface SelectionService {

    List<Chromosome> selectParents(List<Chromosome> population, int selectCount, SelectionType type, EvolutionConfig config);

    SelectionStatistics getLastSelectionStatistics();
}
