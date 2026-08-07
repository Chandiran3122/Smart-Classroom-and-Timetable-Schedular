package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultySearchRequest;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class FacultySpecification {

    public static Specification<FacultyEntity> build(String tenantId, FacultySearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getDepartmentId() != null && !request.getDepartmentId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId().trim()));
            }

            if (request.getDesignation() != null) {
                predicates.add(cb.equal(root.get("designation"), request.getDesignation()));
            }

            if (request.getEmploymentType() != null) {
                predicates.add(cb.equal(root.get("employmentType"), request.getEmploymentType()));
            }

            if (request.getEmploymentStatus() != null) {
                predicates.add(cb.equal(root.get("employmentStatus"), request.getEmploymentStatus()));
            }

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String pattern = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate nameLike = cb.like(cb.lower(root.get("fullName")), pattern);
                Predicate codeLike = cb.like(cb.lower(root.get("employeeCode")), pattern);
                Predicate emailLike = cb.like(cb.lower(root.get("email")), pattern);
                Predicate specLike = cb.like(cb.lower(root.get("specialization")), pattern);
                predicates.add(cb.or(nameLike, codeLike, emailLike, specLike));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
