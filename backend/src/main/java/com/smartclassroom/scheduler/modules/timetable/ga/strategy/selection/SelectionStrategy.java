package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;

import java.util.List;

public interface SelectionStrategy {

    SelectionType getType();

    List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config);
}
