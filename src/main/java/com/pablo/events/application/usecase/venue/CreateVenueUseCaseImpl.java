package com.pablo.events.application.usecase.venue;

import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.ports.in.venue.CreateVenueUseCase;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import com.pablo.events.domain.model.Venue;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateVenueUseCaseImpl implements CreateVenueUseCase {

    private final VenueRepositoryPort venueRepository;

    @Override
    @Transactional
    public Venue create(Venue venue) {
        if (venueRepository.existsByName(venue.getName())) {
            throw new BadRequestException("A venue with name '" + venue.getName() + "' already exists");
        }
        return venueRepository.save(venue);
    }
}
