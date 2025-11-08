package com.epam.destination.management.application.service;

import com.epam.destination.management.application.dto.response.CountryResponse;
import com.epam.destination.management.application.entity.Country;
import com.epam.destination.management.application.repository.CountryRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.impl.CountryServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CountryServiceImplTest {

    @Mock
    private CountryRepository countryRepository;

    @Mock
    private ObjectMapper mapper;

    @InjectMocks
    private CountryServiceImpl countryService;

    @Test
    public void testGetAllCountriesWithData() {
        // Prepare mock data
        Country country1 = new Country();
        Country country2 = new Country();
        List<Country> countries = Arrays.asList(country1, country2);

        CountryResponse countryResponse1 = new CountryResponse();
        CountryResponse countryResponse2 = new CountryResponse();
        List<CountryResponse> responseList = Arrays.asList(countryResponse1, countryResponse2);

        // Mock repository behavior
        when(countryRepository.findAll()).thenReturn(countries);

        // Mock mapper behavior with any() to avoid strict argument matching
        when(mapper.convertValue(any(List.class), any(TypeReference.class))).thenReturn(responseList);

        // Call the method under test
        Response response = countryService.getAllCountries();

        // Verify the results
        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("Countries List", response.getMessage());
        assertEquals(responseList, response.getData());

        // Verify interactions
        verify(countryRepository).findAll();
        verify(mapper).convertValue(any(List.class), any(TypeReference.class));
    }

    @Test
    public void testGetAllCountriesNoData() {
        // Prepare mock data
        List<Country> countries = Collections.emptyList();
        List<CountryResponse> responseList = Collections.emptyList();

        // Mock repository behavior
        when(countryRepository.findAll()).thenReturn(countries);

        // Mock mapper behavior with any() to avoid strict argument matching
        when(mapper.convertValue(any(List.class), any(TypeReference.class))).thenReturn(responseList);

        // Call the method under test
        Response response = countryService.getAllCountries();

        // Verify the results
        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("Countries List", response.getMessage());
        assertEquals(responseList, response.getData());

        // Verify interactions
        verify(countryRepository).findAll();
        verify(mapper).convertValue(any(List.class), any(TypeReference.class));
    }
}
