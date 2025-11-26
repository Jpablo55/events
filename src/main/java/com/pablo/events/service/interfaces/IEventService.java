package com.pablo.events.service.interfaces;

import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface IEventService {
    EventResponse create(EventRequest request);
    Page<EventResponse> getAll(String city, LocalDate dateFrom, Pageable pageable);
    EventResponse getById(Long id);
    EventResponse update(Long id, EventRequest request);
    void delete(Long id);
}