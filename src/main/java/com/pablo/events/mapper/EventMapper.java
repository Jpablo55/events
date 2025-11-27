package com.pablo.events.mapper;


import com.pablo.events.dto.request.EventRequest;
import com.pablo.events.dto.response.EventResponse;
import com.pablo.events.entity.EventEntity;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = {VenueMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EventMapper {
    @Mapping(target = "venue", ignore = true)
    EventEntity toEntity(EventRequest request);

    EventResponse toResponse(EventEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "venue", ignore = true)
    void updateFromRequest(EventRequest request, @MappingTarget EventEntity entity);
}

