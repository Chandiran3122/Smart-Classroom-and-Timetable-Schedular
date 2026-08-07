package com.smartclassroom.scheduler.modules.timetable.ga.operator;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;

import java.util.List;

public interface SelectionOperator {
    List<Chromosome> select(List<Chromosome> population, int selectCount);
}
