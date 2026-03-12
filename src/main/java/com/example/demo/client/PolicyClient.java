package com.example.demo.client;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.models.PolicyMockResponse;
import com.example.demo.models.ClaimMockResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PolicyClient {
    
    private final RestClient restClient;

    public List<PolicyMockResponse> findAllByDNI(String dni) {

        return restClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/polizas")
                .queryParam("dni", dni)
                .build())
            .retrieve()
            .onStatus(HttpStatusCode::isError, (request, response) -> {
                throw new RestClientResponseException(
                    "Error listing policies", 
                    response.getStatusCode(), 
                    response.getStatusText(), 
                    null, null, null);
            })
            .body(new ParameterizedTypeReference<List<PolicyMockResponse>>() {});
    }

    public PolicyMockResponse findById(String id) {

        return restClient.get()
            .uri("/polizas/{id}", id)
            .retrieve()
            .onStatus(status -> status.value() == 404, (request, response) -> {
                throw new ResourceNotFoundException("Policy not found for ID: " + id);
            })
            .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                throw new RestClientResponseException(
                    "Policy service unavailable",
                    response.getStatusCode(),
                    response.getStatusText(),
                    null, null, null);
            })
            .body(PolicyMockResponse.class);
    }

    public List<String> findTermsById(String id) {

        return restClient.get()
            .uri("/polizas/{id}/condiciones", id)
            .retrieve()
            .onStatus(status -> status.value() == 404, (request, response) -> {})
            .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                throw new RestClientResponseException(
                    "Policy service unavailable",
                    response.getStatusCode(),
                    response.getStatusText(),
                    null, null, null);
            })
            .body(new ParameterizedTypeReference<List<String>>() {});
    }

    public List<ClaimMockResponse> findClaimsById(String id) {

        return restClient.get()
            .uri("/polizas/{id}/siniestros", id)
            .retrieve()
            .onStatus(status -> status.value() == 404, (request, response) -> {
                throw new ResourceNotFoundException("No claims found for policy ID: " + id);
            })
            .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                throw new RestClientResponseException(
                    "Policy service unavailable",
                    response.getStatusCode(),
                    response.getStatusText(),
                    null, null, null);
            })
            .body(new ParameterizedTypeReference<List<ClaimMockResponse>>() {});
    }
    
}
