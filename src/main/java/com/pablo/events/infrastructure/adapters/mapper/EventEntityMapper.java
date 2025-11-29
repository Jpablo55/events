package com.pablo.events.infrastructure.adapters.mapper;

import com.pablo.events.domain.model.Event;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EventEntityMapper {

    @Mapping(target = "idVenue",
            expression = "java(eventEntity != null && eventEntity.getVenue() != null ? eventEntity.getVenue().getId() : null)")
    Event toDomain(EventEntity eventEntity);

    // El adapter JPA debe encargarse de buscar el VenueEntity y setearlo antes de persistir.
    @Mapping(target = "venue", ignore = true)
    EventEntity toEntity(Event event);

    // Partial update: ignora venue (lo manejará el adapter si hace falta)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "venue", ignore = true)
    void updateFromDomain(Event domain, @MappingTarget EventEntity entity);
}
