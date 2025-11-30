package com.pablo.events.infrastructure.adapters.out.jpa.spec;

import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public final class EventSpecifications {

    private EventSpecifications() {}

    public static Specification<EventEntity> build(String city,
                                                   LocalDate dateFrom,
                                                   LocalDate dateTo,
                                                   Long venueId,
                                                   String category) {
        Specification<EventEntity> spec = (root, query, cb) -> cb.conjunction();

        if (city != null && !city.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("city")), "%" + city.toLowerCase() + "%"));
        }

        if (dateFrom != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("date"), dateFrom));
        }

        if (dateTo != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("date"), dateTo));
        }

        if (venueId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("venue").get("id"), venueId));
        }

        if (category != null && !category.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("category")), category.toLowerCase()));
        }

        return spec;
    }
}
