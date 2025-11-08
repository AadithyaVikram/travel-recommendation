package com.epam.destination.management.application.controller;

import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.CountryService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("v1/countries")
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    public Response getCountries() {
       return countryService.getAllCountries();

    }

}