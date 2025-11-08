package com.epam.destination.management.application.service;

import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.Response;

public interface DestinationService {
    Response createDestination(DestinationRequest request);
    Response getDestinationNamesByStateId(Long stateId, int page, int size);
    Response deleteDestinationById(Long destinationId);
    Response updateDestination(Long destinationId, DestinationRequest destinationUpdateDetails) ;
}