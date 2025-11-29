package com.pablo.events.application.usecase.event;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.event.CreateEventUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateEventUseCaseImpl implements CreateEventUseCase {

    private final EventRepositoryPort eventRepository;
    private final VenueRepositoryPort venueRepository;

    @Override
    @Transactional
    public Event create(Event event) {
        // Validación duplicado por nombre
        if (eventRepository.existsByName(event.getName())) {
            throw new BadRequestException("An event with name '" + event.getName() + "' already exists");
        }

        // Validar existencia de venue
        Long idVenue = event.getIdVenue();
        if (idVenue == null || venueRepository.findById(idVenue).isEmpty()) {
            throw new ResourceNotFoundException("Venue not found with ID: " + idVenue);
        }

        // Persistir (el adapter JPA hará el mapeo entity <-> domain)
        return eventRepository.save(event);
    }
}
