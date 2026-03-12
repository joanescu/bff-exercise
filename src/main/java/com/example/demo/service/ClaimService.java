package com.example.demo.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.demo.client.ClaimClient;
import com.example.demo.mappers.ClaimMapper;
import com.example.demo.models.ClaimDetailsDTO;
import com.example.demo.models.ClaimMockResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClaimService {
    
    private final ClaimClient claimClient;
    private final ClaimMapper claimMapper;

    @Cacheable("claim_details")
    @CircuitBreaker(name = "wiremock")
    public ClaimDetailsDTO findDetails(String id) {
        ClaimMockResponse mockResponse = claimClient.findDetailsById(id);
        return claimMapper.toDetailsDTO(mockResponse);
    }
}
