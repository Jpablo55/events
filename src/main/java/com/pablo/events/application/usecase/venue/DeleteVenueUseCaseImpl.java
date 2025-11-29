package com.pablo.events.application.usecase.venue;

import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.venue.DeleteVenueUseCase;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteVenueUseCaseImpl implements DeleteVenueUseCase {

    private final VenueRepositoryPort repository;

    @Override
    @Transactional
    public void delete(Long id) {
        if (repository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Venue not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
