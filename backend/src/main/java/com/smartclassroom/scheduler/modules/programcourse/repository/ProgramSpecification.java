package com.smartclassroom.scheduler.modules.programcourse.repository;

import com.smartclassroom.scheduler.modules.programcourse.dto.ProgramSearchRequest;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ProgramSpecification {

    public static Specification<ProgramEntity> build(String tenantId, ProgramSearchRequest request) {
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
                if (request.getName() != null && !request.getName().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.getName().trim().toLowerCase() + "%"));
                }
                if (request.getCode() != null && !request.getCode().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("code")), "%" + request.getCode().trim().toLowerCase() + "%"));
                }
                if (request.getProgramLevel() != null) {
                    predicates.add(cb.equal(root.get("programLevel"), request.getProgramLevel()));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
                if (request.getCoordinatorUserId() != null && !request.getCoordinatorUserId().isBlank()) {
                    predicates.add(cb.equal(root.get("coordinatorUserId"), request.getCoordinatorUserId()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
