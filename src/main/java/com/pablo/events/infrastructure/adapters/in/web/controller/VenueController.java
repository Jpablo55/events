package com.pablo.events.infrastructure.adapters.in.web.controller;

import com.pablo.events.domain.model.Venue;
import com.pablo.events.domain.ports.in.venue.*;
import com.pablo.events.infrastructure.adapters.in.web.dto.*;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.VenueRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.VenueResponse;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {

    private final CreateVenueUseCase createUseCase;
    private final GetAllVenuesUseCase getAllUseCase;
    private final GetVenueUseCase getUseCase;
    private final UpdateVenueUseCase updateUseCase;
    private final DeleteVenueUseCase deleteUseCase;
    private final VenueDtoMapper dtoMapper;

    @PostMapping
    public VenueResponse create(@Valid @RequestBody VenueRequest request) {
        Venue domain = dtoMapper.toDomain(request);
        Venue created = createUseCase.create(domain);
        return dtoMapper.toResponse(created);
    }

    @GetMapping
    public Page<VenueResponse> getAll(@ParameterObject Pageable pageable) {
        Page<Venue> page = getAllUseCase.handle(pageable);
        return page.map(dtoMapper::toResponse);
    }

    @GetMapping("/{id}")
    public VenueResponse getById(@PathVariable Long id) {
        return dtoMapper.toResponse(getUseCase.getById(id));
    }

    @PutMapping("/{id}")
    public VenueResponse update(@PathVariable Long id, @RequestBody VenueRequest request) {
        return dtoMapper.toResponse(updateUseCase.update(id, dtoMapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        deleteUseCase.delete(id);
    }
}
