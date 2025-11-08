package com.epam.destination.management.application.service.impl;

import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.DestinationResponse;
import com.epam.destination.management.application.entity.Destination;
import com.epam.destination.management.application.exception.DestinationException;
import com.epam.destination.management.application.repository.DestinationRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.DestinationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DestinationServiceImpl implements DestinationService {

    private final DestinationRepository destinationRepository;

    private final ObjectMapper mapper;

    @Override
    public Response createDestination(DestinationRequest request) {
        Destination destination=mapper.convertValue(request, Destination.class);
        destinationRepository.save(destination);
        return Response.builder()
                .data(mapper.convertValue(destination,DestinationResponse.class))
                .status(HttpStatus.CREATED)
                .message("Destination created successfully.")
                .build();

    }

    public Response getDestinationNamesByStateId(Long stateId, int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        Page<Destination> destinations = destinationRepository.findByStateStateId(stateId, pageable);
        if(destinations.getContent().isEmpty()){
            throw new DestinationException("Destinations not found for state id : "+ stateId, HttpStatus.NOT_FOUND);
        }
        List<DestinationResponse> destinationResponses=destinations.getContent().stream()
                .map(destination -> mapper.convertValue(destination, DestinationResponse.class))
                .collect(Collectors.toList());

        Page<DestinationResponse> responsePage = new PageImpl<>(
                destinationResponses,
                pageable,
                destinations.getTotalElements()
        );

        return Response.builder()
                .status(HttpStatus.OK)
                .message("Destinations successfully retrieved")
                .data(responsePage)
                .build();
    }


    public Response deleteDestinationById(Long destinationId) {
        Destination destination = getDestination(destinationId);
        destinationRepository.delete(destination);
            return Response.builder()
                    .status(HttpStatus.OK)
                    .message("Destination with ID " + destinationId + " has been successfully deleted.")
                    .build();
    }

    private Destination getDestination(Long destinationId) {
        return destinationRepository.findById(destinationId)
                .orElseThrow(() -> new DestinationException("Destination not found with id: " + destinationId, HttpStatus.NOT_FOUND));
    }

    public Response updateDestination(Long destinationId, DestinationRequest request) {
        getDestination(destinationId);
        Destination destination=mapper.convertValue(request, Destination.class);
        destination.setDestinationId(destinationId);
        destinationRepository.save(destination);
        return Response.builder()
                .data(mapper.convertValue(destination,DestinationResponse.class))
                .status(HttpStatus.OK)
                .message("Destination updated successfully.")
                .build();
    }
}