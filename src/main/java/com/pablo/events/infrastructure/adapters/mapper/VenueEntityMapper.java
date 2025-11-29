package com.pablo.events.infrastructure.adapters.mapper;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.VenueEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenueEntityMapper {
    Venue toDomain(VenueEntity entity);
    VenueEntity toEntity(Venue domain);
}
