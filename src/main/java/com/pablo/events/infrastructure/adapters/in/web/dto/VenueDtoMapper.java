package com.pablo.events.infrastructure.adapters.in.web.dto;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.VenueRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.VenueResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenueDtoMapper {
    Venue toDomain(VenueRequest request);
    VenueResponse toResponse(Venue domain);
}
