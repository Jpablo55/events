package com.pablo.events.infrastructure.adapters.mapper;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.VenueEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VenueEntityMapper {

    // Domain -> Entity. events lo ignoramos aquí (se puede poblar manualmente)
    @Mapping(target = "events", ignore = true)
    VenueEntity toEntity(Venue domain);

    // Entity -> Domain
    @Mapping(target = "id", source = "id")
    Venue toDomain(VenueEntity entity);
}
