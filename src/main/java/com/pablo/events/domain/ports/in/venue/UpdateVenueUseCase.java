package com.pablo.events.domain.ports.in.venue;

import com.pablo.events.domain.model.Venue;

public interface UpdateVenueUseCase {
    Venue update(Long id, Venue venue);
}
