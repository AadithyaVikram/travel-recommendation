package com.epam.destination.management.application.service;

import com.epam.destination.management.application.dto.response.StateResponse;
import com.epam.destination.management.application.entity.State;
import com.epam.destination.management.application.exception.DestinationException;
import com.epam.destination.management.application.repository.StateRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.impl.StateServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StateServiceImplTest {

    @Mock
    private StateRepository stateRepository;

    @Mock
    private ObjectMapper mapper;

    @InjectMocks
    private StateServiceImpl stateService;

    @Test
    public void testGetStatesByCountryWithData() {
        Long countryId = 1L;

        State state1 = new State();
        State state2 = new State();
        List<State> states = Arrays.asList(state1, state2);

        StateResponse stateResponse1 = new StateResponse();
        StateResponse stateResponse2 = new StateResponse();
        List<StateResponse> responseList = Arrays.asList(stateResponse1, stateResponse2);

        when(stateRepository.findByCountryCountryId(ArgumentMatchers.eq(countryId)))
                .thenReturn(states);
        when(mapper.convertValue(ArgumentMatchers.eq(states), ArgumentMatchers.any(TypeReference.class)))
                .thenReturn(responseList);

        Response response = stateService.getStatesByCountry(countryId);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("States list ", response.getMessage());
        assertEquals(responseList, response.getData());

        verify(stateRepository).findByCountryCountryId(ArgumentMatchers.eq(countryId));
        verify(mapper).convertValue(ArgumentMatchers.eq(states), ArgumentMatchers.any(TypeReference.class));
    }

    @Test
    public void testGetStatesByCountryNoData() {
        Long countryId = 1L;

        when(stateRepository.findByCountryCountryId(ArgumentMatchers.eq(countryId)))
                .thenReturn(Collections.emptyList());

        DestinationException thrown = assertThrows(DestinationException.class, () -> {
            stateService.getStatesByCountry(countryId);
        });

        assertEquals("No states with countryId " + countryId, thrown.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, thrown.getStatus());

        verify(stateRepository).findByCountryCountryId(ArgumentMatchers.eq(countryId));
        verify(mapper, never()).convertValue(any(), any(TypeReference.class));
    }
}
