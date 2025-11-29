package com.pablo.events.infrastructure.adapters.in.web.dto;

import com.pablo.events.domain.model.Event;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.EventRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.EventResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventDtoMapper {

    Event toDomain(EventRequest request);

    EventResponse toResponse(Event domain);
}
