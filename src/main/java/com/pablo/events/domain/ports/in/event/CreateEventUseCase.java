package com.pablo.events.domain.ports.in.event;

import com.pablo.events.domain.model.Event;

public interface CreateEventUseCase {
    Event create(Event event);
}
