package com.pablo.events.domain.ports.in.event;

import com.pablo.events.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface GetAllEventsUseCase {
    Page<Event> handle(String city, LocalDate date, Pageable pageable);
}
