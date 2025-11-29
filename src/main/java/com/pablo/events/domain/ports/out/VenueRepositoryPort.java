package com.pablo.events.domain.ports.out;

import com.pablo.events.domain.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface VenueRepositoryPort {
    Venue save(Venue v);
    Optional<Venue> findById(Long id);
    Page<Venue> findAll(Pageable pageable);
    void deleteById(Long id);
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}
