package com.epam.destination.management.application.service;

import com.epam.destination.management.application.dto.response.Response;

public interface StateService {
     Response getStatesByCountry(Long countryId);
}
