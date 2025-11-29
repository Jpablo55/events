package com.pablo.events.infrastructure.adapters.in.web.controller;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.ports.in.event.*;
import com.pablo.events.infrastructure.adapters.in.web.dto.EventDtoMapper;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.EventRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.EventResponse;
import org.springdoc.core.annotations.ParameterObject;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final GetAllEventsUseCase getAllUseCase;
    private final CreateEventUseCase createEventUseCase;
    private final GetEventUseCase getEventUseCase;
    private final UpdateEventUseCase updateEventUseCase;
    private final DeleteEventUseCase deleteEventUseCase;
    private final EventDtoMapper dtoMapper;

    @GetMapping
    public Page<EventResponse> getAll(
            @RequestParam(required=false) String city,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date,
            @ParameterObject Pageable pageable
    ){
        Page<Event> page = getAllUseCase.handle(city, date, pageable);
        return page.map(dtoMapper::toResponse);
    }

    @GetMapping("/{id}")
    public EventResponse getById(@PathVariable Long id) {
        Event e = getEventUseCase.getById(id);
        return dtoMapper.toResponse(e);
    }

    @PostMapping
    public EventResponse create(@Valid @RequestBody EventRequest request){
        Event domain = dtoMapper.toDomain(request);
        Event created = createEventUseCase.create(domain);
        return dtoMapper.toResponse(created);
    }

    @PutMapping("/{id}")
    public EventResponse update(@PathVariable Long id, @RequestBody EventRequest request) {
        Event domain = dtoMapper.toDomain(request);
        Event updated = updateEventUseCase.update(id, domain);
        return dtoMapper.toResponse(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        deleteEventUseCase.delete(id);
    }
}
