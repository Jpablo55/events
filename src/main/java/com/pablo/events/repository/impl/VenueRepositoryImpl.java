package com.pablo.events.repository.impl;

import com.pablo.events.model.Venue;
import com.pablo.events.repository.interfaces.VenueRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class VenueRepositoryImpl implements VenueRepository {

    private final Map<Long, Venue> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Venue save(Venue venue) {
        if (venue.getId() == null) {
            venue.setId(idGenerator.getAndIncrement());
        }
        storage.put(venue.getId(), venue);
        return venue;
    }

    @Override
    public List<Venue> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Venue> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return storage.values().stream()
                .anyMatch(v -> v.getName() != null && v.getName().equalsIgnoreCase(name));
    }
}
