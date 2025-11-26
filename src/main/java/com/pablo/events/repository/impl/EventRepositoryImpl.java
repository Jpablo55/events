package com.pablo.events.repository.impl;

import com.pablo.events.entity.EventEntity;
import com.pablo.events.repository.interfaces.DataEventRepository;
import com.pablo.events.repository.interfaces.IEventRepository;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EventRepositoryImpl implements IEventRepository {

    private final DataEventRepository jpaRepository;

    @Override
    public EventEntity save(EventEntity event) {
        return jpaRepository.save(event);
    }

    @Override
    public Optional<EventEntity> findById(Long id) {
        return jpaRepository.findById(id);
    }

    /**
     * Construye dinámicamente una Specification y ejecuta findAll(spec, pageable).
     * Se inicializa la spec con cb.conjunction() (condición siempre verdadera) para evitar null specs.
     */
    @Override
    public Page<EventEntity> findAll(Pageable pageable, String city, LocalDate date) {

        Specification<EventEntity> spec = (root, query, cb) -> cb.conjunction();

        if (city != null && !city.isBlank()) {
            spec = spec.and((root, query, cb) -> {
                // hacemos un JOIN con venue y filtramos por su campo 'location'
                Join<Object, Object> venueJoin = root.join("venue", JoinType.LEFT);
                return cb.like(cb.lower(venueJoin.get("location")), "%" + city.toLowerCase() + "%");
            });
        }

        if (date != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("date"), date));
        }

        return jpaRepository.findAll(spec, pageable);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, Long id) {
        return jpaRepository.existsByNameAndIdNot(name, id);
    }
}
