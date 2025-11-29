package com.pablo.events.infrastructure.adapters.out.jpa.repository;

import com.pablo.events.infrastructure.adapters.out.jpa.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

public interface DataEventRepository extends JpaRepository<EventEntity, Long>, JpaSpecificationExecutor<EventEntity> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

    @EntityGraph(attributePaths = {"venue"})
    Page<EventEntity> findAll(Specification<EventEntity> spec, Pageable pageable);
}

