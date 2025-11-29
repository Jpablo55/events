package com.pablo.events.application.usecase.venue;


import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.model.Venue;
import com.pablo.events.domain.ports.in.venue.GetVenueUseCase;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetVenueUseCaseImpl implements GetVenueUseCase {

    private final VenueRepositoryPort repository;

    @Override
    @Transactional(readOnly = true)
    public Venue getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));
    }
}
