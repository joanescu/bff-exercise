package com.example.demo.client;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.models.ClaimMockResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ClaimClient {
    
    private final RestClient restClient;

    public ClaimMockResponse findDetailsById(String id) {

        return restClient.get()
            .uri("/siniestros/{id}", id)
            .retrieve()
            .onStatus(status -> status.value() == 404, (request, response) -> {
                throw new ResourceNotFoundException("Claim not found for ID: " + id);
            })
            .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                throw new RuntimeException("Claims service unavailable");
            })
            .body(ClaimMockResponse.class);
    }
}
