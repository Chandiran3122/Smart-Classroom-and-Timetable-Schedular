package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.dto.StudentSearchRequest;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class StudentSpecification {

    public static Specification<StudentEntity> build(String tenantId, StudentSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getDepartmentId() != null && !request.getDepartmentId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId().trim()));
            }

            if (request.getProgramId() != null && !request.getProgramId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("programId"), request.getProgramId().trim()));
            }

            if (request.getSemesterId() != null && !request.getSemesterId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("semesterId"), request.getSemesterId().trim()));
            }

            if (request.getSectionId() != null && !request.getSectionId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("sectionId"), request.getSectionId().trim()));
            }

            if (request.getBatchId() != null && !request.getBatchId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("batchId"), request.getBatchId().trim()));
            }

            if (request.getMentorFacultyId() != null && !request.getMentorFacultyId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("mentorFacultyId"), request.getMentorFacultyId().trim()));
            }

            if (request.getCurrentStatus() != null) {
                predicates.add(cb.equal(root.get("currentStatus"), request.getCurrentStatus()));
            }

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String pattern = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate nameLike = cb.like(cb.lower(root.get("fullName")), pattern);
                Predicate regLike = cb.like(cb.lower(root.get("universityRegistrationNumber")), pattern);
                Predicate rollLike = cb.like(cb.lower(root.get("rollNumber")), pattern);
                Predicate admLike = cb.like(cb.lower(root.get("admissionNumber")), pattern);
                Predicate emailLike = cb.like(cb.lower(root.get("email")), pattern);
                predicates.add(cb.or(nameLike, regLike, rollLike, admLike, emailLike));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
