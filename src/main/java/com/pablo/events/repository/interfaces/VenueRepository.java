package com.pablo.events.repository.interfaces;

import com.pablo.events.model.Venue;
import java.util.List;
import java.util.Optional;

public interface VenueRepository {
    Venue save(Venue venue);
    List<Venue> findAll();
    Optional<Venue> findById(Long id);
    void deleteById(Long id);
    boolean existsByNameIgnoreCase(String name);
}