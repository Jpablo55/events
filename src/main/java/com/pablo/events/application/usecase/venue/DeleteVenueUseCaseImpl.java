package com.pablo.events.application.usecase.venue;

import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.venue.DeleteVenueUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteVenueUseCaseImpl implements DeleteVenueUseCase {
    private final VenueRepositoryPort venueRepository;
    private final EventRepositoryPort eventRepository;

    @Override
    @Transactional
    public void delete(Long id) {
        if (venueRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Venue not found with ID: " + id);
        }

        long linked = eventRepository.countByVenueId(id);
        if (linked > 0) {
            throw new BadRequestException("Cannot delete venue. There are " + linked + " events linked to this venue.");
        }

        venueRepository.deleteById(id);
    }
}

