package com.pablo.events.domain.ports.in.venue;

import com.pablo.events.domain.model.Venue;

public interface GetVenueUseCase {
    Venue getById(Long id);
}
