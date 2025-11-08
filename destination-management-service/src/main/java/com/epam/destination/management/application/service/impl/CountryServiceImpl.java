package com.epam.destination.management.application.service.impl;

import com.epam.destination.management.application.dto.response.CountryResponse;
import com.epam.destination.management.application.entity.Country;
import com.epam.destination.management.application.repository.CountryRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.CountryService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {


    private final CountryRepository countryRepository;
    private final ObjectMapper mapper;

    public Response getAllCountries() {
        List<Country> countries = countryRepository.findAll();
        List<CountryResponse> response=mapper.convertValue(countries, new TypeReference<List<CountryResponse>>() {});
        return Response.builder()
                .status(HttpStatus.OK)
                .message("Countries List")
                .data(response).build();
    }
}

