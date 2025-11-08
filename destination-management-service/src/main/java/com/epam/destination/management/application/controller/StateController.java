package com.epam.destination.management.application.controller;

import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.StateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("v1/states")
public class StateController {

    private final StateService stateService;

    @GetMapping("{countryId}")
    public Response getStatesByCountry(
            @PathVariable("countryId") Long countryId) {
      return stateService.getStatesByCountry(countryId);
    }
}