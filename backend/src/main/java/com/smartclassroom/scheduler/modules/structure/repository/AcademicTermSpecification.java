package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.dto.AcademicTermSearchRequest;
import com.smartclassroom.scheduler.modules.structure.entity.AcademicTermEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class AcademicTermSpecification {

    public static Specification<AcademicTermEntity> build(String tenantId, AcademicTermSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            if (request == null || !Boolean.TRUE.equals(request.getIncludeDeleted())) {
                predicates.add(cb.equal(root.get("isDeleted"), false));
            }

            if (request != null) {
                if (request.getAcademicYearId() != null && !request.getAcademicYearId().isBlank()) {
                    predicates.add(cb.equal(root.get("academicYearId"), request.getAcademicYearId()));
                }
                if (request.getName() != null && !request.getName().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.getName().trim().toLowerCase() + "%"));
                }
                if (request.getCode() != null && !request.getCode().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("code")), "%" + request.getCode().trim().toLowerCase() + "%"));
                }
                if (request.getTermType() != null) {
                    predicates.add(cb.equal(root.get("termType"), request.getTermType()));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
