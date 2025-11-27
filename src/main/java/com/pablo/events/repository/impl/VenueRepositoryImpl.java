package com.pablo.events.repository.impl;

import com.pablo.events.entity.VenueEntity;
import com.pablo.events.repository.interfaces.DataVenueRepository;
import com.pablo.events.repository.interfaces.IVenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VenueRepositoryImpl implements IVenueRepository {

    private final DataVenueRepository jpaRepository;

    @Override
    public VenueEntity save(VenueEntity venue) {
        return jpaRepository.save(venue);
    }

    @Override
    public Optional<VenueEntity> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<VenueEntity> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return jpaRepository.existsByNameIgnoreCase(name);
    }
}

