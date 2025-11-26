package com.pablo.events.service.impl;

import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;
import com.pablo.events.exception.BadRequestException;
import com.pablo.events.exception.ResourceNotFoundException;
import com.pablo.events.mapper.VenueMapper;
import com.pablo.events.model.Venue;
import com.pablo.events.repository.interfaces.VenueRepository;
import com.pablo.events.service.interfaces.IVenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements IVenueService {

    private final VenueRepository venueRepository;
    private final VenueMapper mapper;

    @Override
    public VenueResponse create(VenueRequest request) {
        if (venueRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("A venue with name '" + request.getName() + "' already exists");
        }
        Venue v = mapper.toEntity(request);
        Venue saved = venueRepository.save(v);
        return mapper.toResponse(saved);
    }

    @Override
    public List<VenueResponse> getAll() {
        return venueRepository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public VenueResponse getById(Long id) {
        Venue v = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));
        return mapper.toResponse(v);
    }

    @Override
    public VenueResponse update(Long id, VenueRequest request) {
        Venue existing = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with ID: " + id));
        // Manual update (MapStruct could be used similarly)
        existing.setName(request.getName());
        existing.setLocation(request.getLocation());
        Venue saved = venueRepository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (venueRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Venue not found with ID: " + id);
        }
        venueRepository.deleteById(id);
    }
}

