package com.pablo.events.service.impl;



import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import com.pablo.events.entity.EventEntity;
import com.pablo.events.entity.VenueEntity;
import com.pablo.events.exception.BadRequestException;
import com.pablo.events.exception.ResourceNotFoundException;
import com.pablo.events.mapper.EventMapper;
import com.pablo.events.repository.interfaces.IEventRepository;
import com.pablo.events.repository.interfaces.IVenueRepository;
import com.pablo.events.service.interfaces.IEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService {

    private final IEventRepository eventRepository;     // impl inyectada por interfaz
    private final IVenueRepository venueRepository;     // impl inyectada por interfaz
    private final EventMapper mapper;

    @Override
    @Transactional
    public EventResponse create(EventRequest request) {
        // Validación de duplicado por nombre
        if (eventRepository.existsByName(request.getName())) {
            throw new BadRequestException("An event with name '" + request.getName() + "' already exists");
        }

        // Validar existencia de venue
        VenueEntity venue = venueRepository.findById(request.getIdVenue())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + request.getIdVenue()));

        // Mapear request -> entity y asignar venue
        EventEntity entity = mapper.toEntity(request);
        entity.setVenue(venue);

        EventEntity saved = eventRepository.save(entity);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EventResponse> getAll(String city, LocalDate dateFrom, Pageable pageable) {
        Page<EventEntity> page = eventRepository.findAll(pageable, city, dateFrom);
        return page.map(mapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse getById(Long id) {
        EventEntity e = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));
        return mapper.toResponse(e);
    }

    @Override
    @Transactional
    public EventResponse update(Long id, EventRequest request) {
        EventEntity existing = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));

        // Si se actualiza el nombre, validar duplicados omitiendo el propio id
        if (request.getName() != null && !request.getName().equalsIgnoreCase(existing.getName())
                && eventRepository.existsByName(request.getName())) {
            throw new BadRequestException("An event with name '" + request.getName() + "' already exists");
        }

        // Si se actualiza venue, validar su existencia y setearla
        if (request.getIdVenue() != null && !request.getIdVenue().equals(existing.getVenue().getId())) {
            VenueEntity venue = venueRepository.findById(request.getIdVenue())
                    .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + request.getIdVenue()));
            existing.setVenue(venue);
        }

        // MapStruct partial update (ignores nulls)
        mapper.updateFromRequest(request, existing);

        EventEntity saved = eventRepository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (eventRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Event not found with ID: " + id);
        }
        eventRepository.deleteById(id);
    }
}
