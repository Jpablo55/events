package com.pablo.events.infrastructure.adapters.mapper;

import com.pablo.events.domain.model.User;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserEntityMapper {
    @Mapping(target = "password", ignore = true) // don't expose hashed password to domain unnecessarily
    User toDomain(UserEntity entity);

    @Mapping(target = "roles", source = "roles")
    UserEntity toEntity(User domain);
}
