package com.epam.destination.management.application.controller;

import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.DestinationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("v1/destinations")
@RequiredArgsConstructor
public class DestinationController {

    private final DestinationService destinationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response createDestination(@RequestBody @Valid DestinationRequest request) {
        return destinationService.createDestination(request);
    }
    @GetMapping("/{stateId}")
    public Response getDestinationNamesByStateId(
            @PathVariable("stateId") Long stateId,
            @RequestParam(value="page",defaultValue = "0") int page,
            @RequestParam(value="size",defaultValue = "8") int size) {
        return destinationService.getDestinationNamesByStateId(stateId, page, size);
    }

    @DeleteMapping("/{destinationId}")
    public Response deleteDestination(@PathVariable("destinationId") Long destinationId) {
        return destinationService.deleteDestinationById(destinationId);

    }

    @PatchMapping("{destinationId}")
    public Response updateDestination(@PathVariable("destinationId") Long destinationId, @RequestBody DestinationRequest  destinationUpdateDetails){
        return destinationService.updateDestination(destinationId, destinationUpdateDetails);
    }


}