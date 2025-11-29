package com.pablo.events.infrastructure.adapters.out.jpa.repository;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.domain.ports.out.VenueRepositoryPort;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.VenueEntity;
import com.pablo.events.infrastructure.adapters.mapper.VenueEntityMapper;
import com.pablo.events.infrastructure.adapters.out.jpa.repository.DataVenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VenueJpaAdapter implements VenueRepositoryPort {

    private final DataVenueRepository jpa;
    private final VenueEntityMapper mapper;

    @Override
    public Venue save(Venue v) {
        VenueEntity entity = mapper.toEntity(v);
        VenueEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Venue> findById(Long id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Venue> findAll(Pageable pageable) {
        return jpa.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpa.existsByName(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, Long id) {
        return jpa.existsByNameAndIdNot(name, id);
    }
}
