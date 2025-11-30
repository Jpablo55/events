package com.pablo.events.infrastructure.adapters.out.jpa.repository;

import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface DataEventRepository extends JpaRepository<EventEntity, Long>, JpaSpecificationExecutor<EventEntity> {

    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

    // Sobrecarga con EntityGraph para evitar N+1 cuando se necesite traer venue
    @EntityGraph(attributePaths = {"venue"})
    Page<EventEntity> findAll(Specification<EventEntity> spec, Pageable pageable);

    long countByVenue_Id(Long venueId);
}
