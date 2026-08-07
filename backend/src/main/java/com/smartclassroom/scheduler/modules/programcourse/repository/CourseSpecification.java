package com.smartclassroom.scheduler.modules.programcourse.repository;

import com.smartclassroom.scheduler.modules.programcourse.dto.CourseSearchRequest;
import com.smartclassroom.scheduler.modules.programcourse.entity.CourseEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class CourseSpecification {

    public static Specification<CourseEntity> build(String tenantId, CourseSearchRequest request) {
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
                if (request.getName() != null && !request.getName().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.getName().trim().toLowerCase() + "%"));
                }
                if (request.getCode() != null && !request.getCode().isBlank()) {
                    predicates.add(cb.like(cb.lower(root.get("code")), "%" + request.getCode().trim().toLowerCase() + "%"));
                }
                if (request.getCourseType() != null) {
                    predicates.add(cb.equal(root.get("courseType"), request.getCourseType()));
                }
                if (request.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), request.getStatus()));
                }
                if (request.getMinCredits() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("credits"), request.getMinCredits()));
                }
                if (request.getMaxCredits() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("credits"), request.getMaxCredits()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
