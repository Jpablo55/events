package com.pablo.events.domain.ports.in.event;

import com.pablo.events.domain.model.Event;

public interface UpdateEventUseCase {
    Event update(Long id, Event event);
}