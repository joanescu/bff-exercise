package com.example.demo.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.example.demo.client.PolicyClient;
import com.example.demo.mappers.PolicyMapper;
import com.example.demo.mappers.ClaimMapper;
import com.example.demo.models.PolicyDTO;
import com.example.demo.models.PolicyDetailsDTO;
import com.example.demo.models.PolicyMockResponse;
import com.example.demo.models.ClaimDTO;
import com.example.demo.models.ClaimMockResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PolicyService {
    
    private final PolicyClient policyClient;
    private final PolicyMapper policyMapper;
    private final ClaimMapper claimMapper;

    @Cacheable("policies")
    @CircuitBreaker(name = "wiremock")
    public List<PolicyDTO> findAllByDNI(String dni) {
        List<PolicyMockResponse> mockResponse = policyClient.findAllByDNI(dni);
        return policyMapper.toDTOList(mockResponse);
    }

    @Cacheable("policy_details")
    @CircuitBreaker(name = "wiremock")
    public PolicyDetailsDTO findDetails(String id) {
        List<String> terms = policyClient.findTermsById(id);
        PolicyMockResponse mockResponse = policyClient.findById(id);
        return policyMapper.toDetailsDTO(mockResponse, terms);
    }

    @Cacheable("policy_claims")
    @CircuitBreaker(name = "wiremock")
    public List<ClaimDTO> findClaims(String id) {
        List<ClaimMockResponse> mockResponse = policyClient.findClaimsById(id);
        return claimMapper.toDTOList(mockResponse);
    }
    
}
