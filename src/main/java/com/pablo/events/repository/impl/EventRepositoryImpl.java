package com.pablo.events.repository.impl;

import com.pablo.events.model.Event;
import com.pablo.events.repository.interfaces.EventRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EventRepositoryImpl implements EventRepository {

    private final Map<Long, Event> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Event save(Event event) {
        if (event.getId() == null) {
            event.setId(idGenerator.getAndIncrement());
        }
        storage.put(event.getId(), event);
        return event;
    }

    @Override
    public List<Event> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Event> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return storage.values().stream()
                .anyMatch(e -> e.getName() != null && e.getName().equalsIgnoreCase(name));
    }
}