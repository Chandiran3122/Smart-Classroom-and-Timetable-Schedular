package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumSearchRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class CurriculumSpecification {

    public static Specification<CurriculumEntity> build(String tenantId, CurriculumSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String term = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate codeMatch = cb.like(cb.lower(root.get("code")), term);
                Predicate nameMatch = cb.like(cb.lower(root.get("name")), term);
                Predicate regMatch = cb.like(cb.lower(root.get("academicRegulation")), term);
                predicates.add(cb.or(codeMatch, nameMatch, regMatch));
            }

            if (request.getDepartmentId() != null && !request.getDepartmentId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId()));
            }

            if (request.getProgramId() != null && !request.getProgramId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("programId"), request.getProgramId()));
            }

            if (request.getAcademicYearId() != null && !request.getAcademicYearId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("academicYearId"), request.getAcademicYearId()));
            }

            if (request.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), request.getStatus()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
