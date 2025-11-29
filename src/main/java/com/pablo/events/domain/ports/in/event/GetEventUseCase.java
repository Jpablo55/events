package com.pablo.events.domain.ports.in.event;

import com.pablo.events.domain.model.Event;

public interface GetEventUseCase {
    Event getById(Long id);
}

