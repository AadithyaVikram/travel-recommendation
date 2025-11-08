package com.epam.destination.management.application.controller;

import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.StateService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StateController.class)
@AutoConfigureMockMvc
public class StateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StateService stateService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetStatesByCountry() throws Exception {
        Long countryId = 1L;
        Response response = new Response();

        when(stateService.getStatesByCountry(countryId)).thenReturn(response);

        mockMvc.perform(get("/v1/states/{countryId}", countryId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));

        verify(stateService).getStatesByCountry(countryId);
    }
}
