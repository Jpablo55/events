package com.pablo.events.mapper;


import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import com.pablo.events.entity.EventEntity;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EventMapper {

    // No INSTANCE cuando usamos componentModel = "spring"

    @Mapping(target = "venue", ignore = true) // lo seteamos en el service
    EventEntity toEntity(EventRequest request);

    EventResponse toResponse(EventEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "venue", ignore = true)
    void updateFromRequest(EventRequest request, @MappingTarget EventEntity entity);
}
