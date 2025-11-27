package com.pablo.events.mapper;

import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;
import com.pablo.events.entity.VenueEntity;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface VenueMapper {

    VenueEntity toEntity(VenueRequest request);

    VenueResponse toResponse(VenueEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromRequest(VenueRequest request, @MappingTarget VenueEntity entity);
}
