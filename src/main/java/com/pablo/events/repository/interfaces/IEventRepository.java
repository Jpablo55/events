package com.pablo.events.repository.interfaces;

import com.pablo.events.entity.EventEntity;import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface IEventRepository {
    EventEntity save(EventEntity event);
    Optional<EventEntity> findById(Long id);

    /**
     * Búsqueda paginada con filtros opcionales.
     * - pageable: page/size/sort
     * - city: filtro por ciudad (puede mapear al campo venue.location o event.city según tu diseño)
     * - date: filtro por fecha (igual a date)
     */
    Page<EventEntity> findAll(Pageable pageable, String city, LocalDate date);

    void deleteById(Long id);

    // Validaciones utilitarias
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}

