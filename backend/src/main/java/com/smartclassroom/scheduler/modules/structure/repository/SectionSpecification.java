package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.dto.SectionSearchRequest;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class SectionSpecification {

    public static Specification<SectionEntity> build(String tenantId, SectionSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            if (request == null || !Boolean.TRUE.equals(request.getIncludeDeleted())) {
                predicates.add(cb.equal(root.get("isDeleted"), false));
            }

            if (request != null) {
                if (request.getDepartmentId() != null && !request.getDepartmentId().isBlank()) {
                    predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId()));
                }
                if (request.getProgramId() != null && !request.getProgramId().isBlank()) {
                    predicates.add(cb.equal(root.get("programId"), request.getProgramId()));
                }
                if (request.getSemesterId() != null && !request.getSemesterId().isBlank()) {
                    predicates.add(cb.equal(root.get("semesterId"), request.getSemesterId()));
                }
                if (request.getCode() != null && !request.getCode().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("code")), "%" + request.getCode().trim().toLowerCase() + "%"));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
