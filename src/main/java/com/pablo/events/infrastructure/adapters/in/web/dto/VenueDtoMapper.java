package com.pablo.events.infrastructure.adapters.in.web.dto;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.VenueRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.VenueResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VenueDtoMapper {

    // Request -> Domain (ignore id coming from client)
    @Mapping(target = "id", ignore = true)
    Venue toDomain(VenueRequest request);

    // Domain -> Response
    VenueResponse toResponse(Venue domain);
}
