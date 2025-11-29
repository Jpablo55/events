package com.pablo.events.infrastructure.adapters.out.jpa.spec;

import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public final class EventSpecifications {

    private EventSpecifications() {}

    public static Specification<EventEntity> build(String city, LocalDate date) {
        return (root, query, cb) -> {
            // predicado inicial (TRUE)
            var predicate = cb.conjunction();

            if (city != null && !city.isBlank()) {
                // join con venue y filtro por location (case-insensitive)
                Join<Object, Object> venueJoin = root.join("venue", JoinType.LEFT);
                predicate = cb.and(predicate,
                        cb.like(cb.lower(venueJoin.get("location")), "%" + city.toLowerCase() + "%"));
            }

            if (date != null) {
                predicate = cb.and(predicate, cb.equal(root.get("date"), date));
            }

            return predicate;
        };
    }
}
