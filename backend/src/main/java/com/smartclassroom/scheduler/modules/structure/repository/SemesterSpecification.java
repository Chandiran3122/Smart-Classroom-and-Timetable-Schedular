package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.dto.SemesterSearchRequest;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class SemesterSpecification {

    public static Specification<SemesterEntity> build(String tenantId, SemesterSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            if (request == null || !Boolean.TRUE.equals(request.getIncludeDeleted())) {
                predicates.add(cb.equal(root.get("isDeleted"), false));
            }

            if (request != null) {
                if (request.getProgramId() != null && !request.getProgramId().isBlank()) {
                    predicates.add(cb.equal(root.get("programId"), request.getProgramId()));
                }
                if (request.getAcademicTermId() != null && !request.getAcademicTermId().isBlank()) {
                    predicates.add(cb.equal(root.get("academicTermId"), request.getAcademicTermId()));
                }
                if (request.getSemesterNumber() != null) {
                    predicates.add(cb.equal(root.get("semesterNumber"), request.getSemesterNumber()));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
