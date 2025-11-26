package com.pablo.events.service.impl;

import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;
import com.pablo.events.entity.VenueEntity;
import com.pablo.events.exception.BadRequestException;
import com.pablo.events.exception.ResourceNotFoundException;
import com.pablo.events.mapper.VenueMapper;
import com.pablo.events.repository.interfaces.IVenueRepository;
import com.pablo.events.service.interfaces.IVenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements IVenueService {

    private final IVenueRepository venueRepository;
    private final VenueMapper mapper;

    @Override
    @Transactional
    public VenueResponse create(VenueRequest request) {
        if (venueRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("A venue with name '" + request.getName() + "' already exists");
        }
        VenueEntity entity = mapper.toEntity(request);
        VenueEntity saved = venueRepository.save(entity);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VenueResponse> getAll() {
        return venueRepository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VenueResponse getById(Long id) {
        VenueEntity v = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));
        return mapper.toResponse(v);
    }

    @Override
    @Transactional
    public VenueResponse update(Long id, VenueRequest request) {
        VenueEntity existing = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));

        // Validar duplicados (otro venue con mismo nombre)
        if (venueRepository.existsByNameIgnoreCase(request.getName()) && !existing.getName().equalsIgnoreCase(request.getName())) {
            throw new BadRequestException("A venue with name '" + request.getName() + "' already exists");
        }

        existing.setName(request.getName());
        existing.setLocation(request.getLocation());

        VenueEntity saved = venueRepository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (venueRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Venue not found with ID: " + id);
        }
        venueRepository.deleteById(id);
    }
}

