package com.pablo.events.infrastructure.adapters.out.jpa.repository;

import com.pablo.events.infrastructure.adapters.out.jpa.entity.VenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataVenueRepository extends JpaRepository<VenueEntity, Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}
