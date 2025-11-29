package com.pablo.events.application.usecase.venue;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.domain.ports.in.venue.GetAllVenuesUseCase;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetAllVenuesUseCaseImpl implements GetAllVenuesUseCase {

    private final VenueRepositoryPort repository;

    @Override
    @Transactional(readOnly = true)
    public Page<Venue> handle(Pageable pageable) {
        return repository.findAll(pageable);
    }
}
