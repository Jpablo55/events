package com.pablo.events.domain.ports.in.venue;

import com.pablo.events.domain.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GetAllVenuesUseCase {
    Page<Venue> handle(Pageable pageable);
}