package com.epam.destination.management.application.controller;

import com.epam.destination.management.application.data.TestData;
import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.DestinationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DestinationController.class)
@AutoConfigureMockMvc
public class DestinationControllerTest extends TestData {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DestinationService destinationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateDestination() throws Exception {
        DestinationRequest request = getDestinationRequest();

        Response response = new Response();
        when(destinationService.createDestination(any(DestinationRequest.class))).thenReturn(response);

        mockMvc.perform(post("/v1/destinations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    public void testGetDestinationNamesByStateId() throws Exception {
        Long stateId = 1L;
        Response response = new Response();
        when(destinationService.getDestinationNamesByStateId(eq(stateId), anyInt(), anyInt())).thenReturn(response);

        mockMvc.perform(get("/v1/destinations/{stateId}", stateId)
                        .param("page", "0")
                        .param("size", "8"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    public void testDeleteDestination() throws Exception {
        Long destinationId = 1L;
        Response response = new Response();
        when(destinationService.deleteDestinationById(eq(destinationId))).thenReturn(response);

        mockMvc.perform(delete("/v1/destinations/{destinationId}", destinationId))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    public void testUpdateDestination() throws Exception {
        Long destinationId = 1L;
        DestinationRequest request = getDestinationRequest();

        Response response = new Response();
        when(destinationService.updateDestination(eq(destinationId), any(DestinationRequest.class))).thenReturn(response);

        mockMvc.perform(patch("/v1/destinations/{destinationId}", destinationId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }
}
