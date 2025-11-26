package com.pablo.events.service.impl;

import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import com.pablo.events.exception.BadRequestException;
import com.pablo.events.exception.ResourceNotFoundException;
import com.pablo.events.mapper.EventMapper;
import com.pablo.events.model.Event;
import com.pablo.events.repository.interfaces.EventRepository;
import com.pablo.events.repository.interfaces.VenueRepository;
import com.pablo.events.service.interfaces.IEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository; // needed to validate venue existence in extended versions
    private final EventMapper mapper;

    @Override
    public EventResponse create(EventRequest request) {
        // Example validation: ensure event name not duplicate
        if (eventRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("An event with name '" + request.getName() + "' already exists");
        }

        Event entity = mapper.toEntity(request);
        Event saved = eventRepository.save(entity);
        return mapper.toResponse(saved);
    }

    @Override
    public List<EventResponse> getAll() {
        return eventRepository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EventResponse getById(Long id) {
        Event e = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));
        return mapper.toResponse(e);
    }

    @Override
    public EventResponse update(Long id, EventRequest request) {
        Event existing = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));

        // Use MapStruct update (ignores nulls)
        mapper.updateFromRequest(request, existing);

        Event saved = eventRepository.save(existing); // in-memory save will overwrite
        return mapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (eventRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Event not found with ID: " + id);
        }
        eventRepository.deleteById(id);
    }
}
