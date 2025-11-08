package com.epam.destination.management.application.service.impl;

import com.epam.destination.management.application.dto.response.StateResponse;
import com.epam.destination.management.application.entity.State;
import com.epam.destination.management.application.exception.DestinationException;
import com.epam.destination.management.application.repository.StateRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.StateService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements StateService {
    private final StateRepository stateRepository;
    private final ObjectMapper mapper;

    public Response getStatesByCountry(Long countryId) {
        List<State> states = stateRepository.findByCountryCountryId(countryId);
        if (states.isEmpty()){
            throw new DestinationException("No states with countryId "+countryId,HttpStatus.NOT_FOUND);
        }
        List<StateResponse> response = mapper.convertValue(states, new TypeReference<List<StateResponse>>() {});
        return Response.builder()
                .status(HttpStatus.OK)
                .message("States list ")
                .data(response)
                .build();
    }
}
