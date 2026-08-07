package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.dto.RoomSearchRequest;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class RoomSpecification {

    public static Specification<RoomEntity> build(String tenantId, RoomSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("tenantId"), tenantId));
            predicates.add(cb.equal(root.get("isDeleted"), false));

            if (request.getBuildingId() != null && !request.getBuildingId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("buildingId"), request.getBuildingId().trim()));
            }

            if (request.getDepartmentId() != null && !request.getDepartmentId().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("departmentId"), request.getDepartmentId().trim()));
            }

            if (request.getRoomType() != null) {
                predicates.add(cb.equal(root.get("roomType"), request.getRoomType()));
            }

            if (request.getMinCapacity() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("capacity"), request.getMinCapacity()));
            }

            if (request.getCurrentStatus() != null) {
                predicates.add(cb.equal(root.get("currentStatus"), request.getCurrentStatus()));
            }

            if (request.getIsAirConditioned() != null) {
                predicates.add(cb.equal(root.get("isAirConditioned"), request.getIsAirConditioned()));
            }

            if (request.getIsSmartClassroom() != null) {
                predicates.add(cb.equal(root.get("isSmartClassroom"), request.getIsSmartClassroom()));
            }

            if (request.getIsProjectorAvailable() != null) {
                predicates.add(cb.equal(root.get("isProjectorAvailable"), request.getIsProjectorAvailable()));
            }

            if (request.getSearchTerm() != null && !request.getSearchTerm().trim().isEmpty()) {
                String pattern = "%" + request.getSearchTerm().trim().toLowerCase() + "%";
                Predicate codeLike = cb.like(cb.lower(root.get("roomCode")), pattern);
                Predicate numberLike = cb.like(cb.lower(root.get("roomNumber")), pattern);
                Predicate nameLike = cb.like(cb.lower(root.get("roomName")), pattern);
                predicates.add(cb.or(codeLike, numberLike, nameLike));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
