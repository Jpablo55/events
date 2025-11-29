package com.pablo.events.domain.ports.out;

import com.pablo.events.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface EventRepositoryPort {
    Event save(Event e);
    Optional<Event> findById(Long id);
    Page<Event> findAllByFilters(String city, LocalDate date, Pageable pageable);
    void deleteById(Long id);
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}
