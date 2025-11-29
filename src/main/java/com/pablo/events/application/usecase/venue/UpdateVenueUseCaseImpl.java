package com.pablo.events.application.usecase.venue;


import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.model.Venue;
import com.pablo.events.domain.ports.in.venue.UpdateVenueUseCase;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateVenueUseCaseImpl implements UpdateVenueUseCase {

    private final VenueRepositoryPort repository;

    @Override
    @Transactional
    public Venue update(Long id, Venue venue) {
        Venue existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));

        // check duplicate name excluding current id
        if (venue.getName() != null
                && !venue.getName().equalsIgnoreCase(existing.getName())
                && repository.existsByName(venue.getName())) {
            throw new BadRequestException("A venue with name '" + venue.getName() + "' already exists");
        }

        if (venue.getName() != null) existing.setName(venue.getName());
        if (venue.getLocation() != null) existing.setLocation(venue.getLocation());

        return repository.save(existing);
    }
}