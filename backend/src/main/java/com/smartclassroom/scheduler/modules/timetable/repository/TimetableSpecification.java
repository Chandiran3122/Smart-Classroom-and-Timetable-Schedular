package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class TimetableSpecification {

    public static Specification<TimetableEntity> buildSearchSpec(
            String tenantId, String semesterId, String departmentId, String sectionId, TimetableStatus status) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.isFalse(root.get("isDeleted")));

            if (semesterId != null && !semesterId.isEmpty())
                predicates.add(cb.equal(root.get("semesterId"), semesterId));
            if (departmentId != null && !departmentId.isEmpty())
                predicates.add(cb.equal(root.get("departmentId"), departmentId));
            if (sectionId != null && !sectionId.isEmpty())
                predicates.add(cb.equal(root.get("sectionId"), sectionId));
            if (status != null)
                predicates.add(cb.equal(root.get("status"), status));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
