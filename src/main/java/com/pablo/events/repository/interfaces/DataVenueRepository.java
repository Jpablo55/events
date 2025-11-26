package com.pablo.events.repository.interfaces;

import com.pablo.events.entity.VenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DataVenueRepository extends JpaRepository<VenueEntity, Long> {
    Optional<VenueEntity> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}