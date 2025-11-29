package com.pablo.events.infrastructure.adapters.out.jpa.repository;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.VenueEntity;
import com.pablo.events.infrastructure.adapters.out.jpa.spec.EventSpecifications;
import com.pablo.events.infrastructure.adapters.out.jpa.repository.DataEventRepository;
import com.pablo.events.infrastructure.adapters.out.jpa.repository.DataVenueRepository;
import com.pablo.events.infrastructure.adapters.mapper.EventEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EventJpaAdapter implements EventRepositoryPort {

    private final DataEventRepository jpa;
    private final DataVenueRepository venueJpa;         // para obtener VenueEntity por id
    private final EventEntityMapper mapper;

    @Override
    public Event save(Event event) {
        EventEntity entity = mapper.toEntity(event);

        // Si el domain trae idVenue, asociamos la entidad VenueEntity (sólo si existe)
        if (event.getIdVenue() != null) {
            Optional<VenueEntity> maybeVenue = venueJpa.findById(event.getIdVenue());
            maybeVenue.ifPresent(entity::setVenue);
            // Si prefieres lanzar error cuando no existe el venue, hazlo aquí o en UseCase (recomendado en UseCase).
        }

        EventEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Event> findById(Long id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Event> findAllByFilters(String city, LocalDate date, Pageable pageable) {
        var spec = com.pablo.events.infrastructure.adapters.out.jpa.spec.EventSpecifications.build(city, date);
        return jpa.findAll(spec, pageable).map(mapper::toDomain);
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
