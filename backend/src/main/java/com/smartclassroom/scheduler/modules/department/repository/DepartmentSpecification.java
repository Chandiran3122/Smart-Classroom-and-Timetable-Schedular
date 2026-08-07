package com.smartclassroom.scheduler.modules.department.repository;

import com.smartclassroom.scheduler.modules.department.dto.DepartmentSearchRequest;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class DepartmentSpecification {

    public static Specification<DepartmentEntity> build(String tenantId, DepartmentSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Always scope to Tenant
            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            // Soft-deleted filter
            if (request == null || !Boolean.TRUE.equals(request.getIncludeDeleted())) {
                predicates.add(cb.equal(root.get("isDeleted"), false));
            }

            if (request != null) {
                if (request.getName() != null && !request.getName().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.getName().trim().toLowerCase() + "%"));
                }
                if (request.getCode() != null && !request.getCode().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("code")), "%" + request.getCode().trim().toLowerCase() + "%"));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
                if (request.getDepartmentType() != null) {
                    predicates.add(cb.equal(root.get("departmentType"), request.getDepartmentType()));
                }
                if (request.getSchoolName() != null && !request.getSchoolName().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("schoolName")), "%" + request.getSchoolName().trim().toLowerCase() + "%"));
                }
                if (request.getHodUserId() != null && !request.getHodUserId().isBlank()) {
                    predicates.add(cb.equal(root.get("hodUserId"), request.getHodUserId()));
                }
                if (request.getStartDate() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("createdAt"), request.getStartDate().atStartOfDay()));
                }
                if (request.getEndDate() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("createdAt"), request.getEndDate().atTime(23, 59, 59)));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
