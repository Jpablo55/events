package com.pablo.events.mapper;

import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;
import com.pablo.events.model.Venue;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenueMapper {
    Venue toEntity(VenueRequest request);
    VenueResponse toResponse(Venue entity);
}