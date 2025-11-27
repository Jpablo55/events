package com.pablo.events.repository.interfaces;

import com.pablo.events.entity.VenueEntity;

import java.util.Optional;


import java.util.List;

public interface IVenueRepository {
    VenueEntity save(VenueEntity venue);
    Optional<VenueEntity> findById(Long id);
    List<VenueEntity> findAll();
    void deleteById(Long id);
    boolean existsByNameIgnoreCase(String name);
}
