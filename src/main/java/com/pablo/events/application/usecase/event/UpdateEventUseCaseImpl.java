package com.pablo.events.application.usecase.event;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.event.UpdateEventUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateEventUseCaseImpl implements UpdateEventUseCase {

    private final EventRepositoryPort eventRepository;
    private final VenueRepositoryPort venueRepository;

    @Override
    @Transactional
    public Event update(Long id, Event event) {
        Event existing = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));

        // Validar duplicado si cambia el nombre (excluye el mismo id)
        if (event.getName() != null
                && !event.getName().equalsIgnoreCase(existing.getName())
                && eventRepository.existsByName(event.getName())) {
            throw new BadRequestException("An event with name '" + event.getName() + "' already exists");
        }

        // Validar y setear nuevo venue si cambia
        if (event.getIdVenue() != null && !event.getIdVenue().equals(existing.getIdVenue())) {
            if (venueRepository.findById(event.getIdVenue()).isEmpty()) {
                throw new ResourceNotFoundException("Venue not found with ID: " + event.getIdVenue());
            }
            existing.setIdVenue(event.getIdVenue());
        }

        // Merge de campos (partial update)
        if (event.getName() != null) existing.setName(event.getName());
        if (event.getDate() != null) existing.setDate(event.getDate());
        if (event.getCategory() != null) existing.setCategory(event.getCategory());
        if (event.getCity() != null) existing.setCity(event.getCity());
        if (event.getDescription() != null) existing.setDescription(event.getDescription());

        return eventRepository.save(existing);
    }
}
