package com.pablo.events.mapper;

import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import com.pablo.events.model.Event;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface EventMapper {

    Event toEntity(EventRequest request);

    EventResponse toResponse(Event entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromRequest(EventRequest request, @MappingTarget Event entity);
}
