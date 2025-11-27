// File: src/main/java/com/pablo/events/controller/VenueController.java
package com.pablo.events.controller;


import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;
import com.pablo.events.service.interfaces.IVenueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {

    private final IVenueService venueService;

    @PostMapping
    public VenueResponse create(@Valid @RequestBody VenueRequest request) {
        return venueService.create(request);
    }

    @GetMapping
    public List<VenueResponse> getAll() {
        return venueService.getAll();
    }

    @GetMapping("/{id}")
    public VenueResponse getById(@PathVariable Long id) {
        return venueService.getById(id);
    }

    @PutMapping("/{id}")
    public VenueResponse update(@PathVariable Long id, @Valid@RequestBody VenueRequest request) {
        return venueService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        venueService.delete(id);
    }
}
