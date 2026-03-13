package com.example.demo.service;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.client.ClaimClient;
import com.example.demo.client.PolicyClient;
import com.example.demo.mappers.ClaimMapper;
import com.example.demo.models.ClaimDetailsDTO;
import com.example.demo.models.ClaimResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClaimService {
    
    private final ClaimClient claimClient;
    private final ClaimMapper claimMapper;
    private final PolicyClient policyClient;

    @CircuitBreaker(name = "policyService")
    public ClaimDetailsDTO findDetails(String id) {
        checkClaimOwnership(id);
        ClaimResponse claim = claimClient.getClaim(id);
        return claimMapper.toDetailsDTO(claim);
    }

    public void checkClaimOwnership(String claimId) {
        String dni = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean authorized = policyClient.getPolicies(dni)
            .stream()
            .anyMatch(policy -> policyClient.getClaims(policy.polizaId())
                .stream()
                .anyMatch(claim -> claim.siniestroId().equals(claimId)));

        if (!authorized)
            throw new AccessDeniedException("You do not have permission to access this claim");
    }
}
