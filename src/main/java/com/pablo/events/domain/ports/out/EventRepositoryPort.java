package com.pablo.events.domain.ports.out;

import com.pablo.events.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface EventRepositoryPort {
    Event save(Event e);
    Optional<Event> findById(Long id);

    Page<Event> findAllByFilters(String city,
                                 LocalDate dateFrom,
                                 LocalDate dateTo,
                                 Long venueId,
                                 String category,
                                 Pageable pageable);

    void deleteById(Long id);
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
    long countByVenueId(Long venueId);

}
