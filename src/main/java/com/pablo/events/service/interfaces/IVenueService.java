package com.pablo.events.service.interfaces;


import com.pablo.events.dto.request.VenueRequest;
import com.pablo.events.dto.response.VenueResponse;

import java.util.List;

public interface IVenueService {
    VenueResponse create(VenueRequest request);
    List<VenueResponse> getAll();
    VenueResponse getById(Long id);
    VenueResponse update(Long id, VenueRequest request);
    void delete(Long id);
}
