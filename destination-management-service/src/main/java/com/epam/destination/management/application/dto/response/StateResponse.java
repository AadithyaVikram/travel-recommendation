package com.epam.destination.management.application.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class StateResponse {
    private Long stateId;
    private String stateName;
    private String imageUrl;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private CountryResponse country;
}

