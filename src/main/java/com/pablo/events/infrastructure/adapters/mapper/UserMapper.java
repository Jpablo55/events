package com.pablo.events.infrastructure.adapters.mapper;

import com.pablo.events.domain.model.User;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.RegisterRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User toDomain(RegisterRequest request);
}
