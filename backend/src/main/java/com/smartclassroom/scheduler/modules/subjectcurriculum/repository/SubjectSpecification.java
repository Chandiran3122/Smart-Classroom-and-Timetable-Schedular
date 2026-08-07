package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectSearchRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class SubjectSpecification {

    public static Specification<SubjectEntity> build(String tenantId, SubjectSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String term = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate codeMatch = cb.like(cb.lower(root.get("code")), term);
                Predicate nameMatch = cb.like(cb.lower(root.get("name")), term);
                Predicate shortNameMatch = cb.like(cb.lower(root.get("shortName")), term);
                predicates.add(cb.or(codeMatch, nameMatch, shortNameMatch));
            }

            if (request.getDepartmentId() != null && !request.getDepartmentId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId()));
            }

            if (request.getProgramId() != null && !request.getProgramId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("programId"), request.getProgramId()));
            }

            if (request.getSemesterId() != null && !request.getSemesterId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("semesterId"), request.getSemesterId()));
            }

            if (request.getAcademicTermId() != null && !request.getAcademicTermId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("academicTermId"), request.getAcademicTermId()));
            }

            if (request.getSubjectType() != null) {
                predicates.add(cb.equal(root.get("subjectType"), request.getSubjectType()));
            }

            if (request.getSubjectCategory() != null) {
                predicates.add(cb.equal(root.get("subjectCategory"), request.getSubjectCategory()));
            }

            if (request.getCredits() != null) {
                predicates.add(cb.equal(root.get("credits"), request.getCredits()));
            }

            if (request.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), request.getStatus()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
