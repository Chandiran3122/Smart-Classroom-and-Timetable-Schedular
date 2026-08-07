package com.smartclassroom.scheduler.modules.subjectcurriculum.repository;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupSearchRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ElectiveGroupSpecification {

    public static Specification<ElectiveGroupEntity> build(String tenantId, ElectiveGroupSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String term = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate codeMatch = cb.like(cb.lower(root.get("code")), term);
                Predicate nameMatch = cb.like(cb.lower(root.get("name")), term);
                predicates.add(cb.or(codeMatch, nameMatch));
            }

            if (request.getCurriculumId() != null && !request.getCurriculumId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("curriculumId"), request.getCurriculumId()));
            }

            if (request.getSemesterId() != null && !request.getSemesterId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("semesterId"), request.getSemesterId()));
            }

            if (request.getElectiveType() != null) {
                predicates.add(cb.equal(root.get("electiveType"), request.getElectiveType()));
            }

            if (request.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), request.getStatus()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
