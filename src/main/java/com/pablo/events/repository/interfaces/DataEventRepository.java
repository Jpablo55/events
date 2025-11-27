package com.pablo.events.repository.interfaces;

import com.pablo.events.entity.EventEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DataEventRepository extends JpaRepository<EventEntity, Long>, JpaSpecificationExecutor<EventEntity> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
    /**
     * Sobrecarga de findAll que aplica un EntityGraph para traer 'venue' y evitar N+1.
     * Spring Data considerará esta firma cuando invoques findAll(spec, pageable).
     */
    @EntityGraph(attributePaths = {"venue"})
    Page<EventEntity> findAll(org.springframework.data.jpa.domain.Specification<EventEntity> spec, Pageable pageable);

}

