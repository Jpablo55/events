package com.pablo.events.service.interfaces;

import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;

import java.util.List;

public interface IEventService {
    EventResponse create(EventRequest request);
    List<EventResponse> getAll();
    EventResponse getById(Long id);
    EventResponse update(Long id, EventRequest request);
    void delete(Long id);
}