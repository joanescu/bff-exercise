package com.example.demo.service;

import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import com.example.demo.client.PolicyClient;
import com.example.demo.mappers.PolicyMapper;
import com.example.demo.mappers.ClaimMapper;
import com.example.demo.models.PolicyDTO;
import com.example.demo.models.PolicyDetailsDTO;
import com.example.demo.models.PolicyResponse;
import com.example.demo.models.ClaimDTO;
import com.example.demo.models.ClaimResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PolicyService {
    
    private final PolicyClient policyClient;
    private final PolicyMapper policyMapper;
    private final ClaimMapper claimMapper;
    private final SecurityService securityService;

    @CircuitBreaker(name = "policyService")
    public List<PolicyDTO> findAll() {
        String dni = securityService.getAuthDni();
        List<PolicyResponse> policies = policyClient.getPolicies(dni);
        return policyMapper.toDTOList(policies);
    }
    
    @CircuitBreaker(name = "policyService")
    public PolicyDetailsDTO findDetails(String id) {
        checkPolicyOwnership(id);
        List<String> terms = policyClient.getTerms(id);
        PolicyResponse policy = policyClient.getPolicy(id);
        return policyMapper.toDetailsDTO(policy, terms);
    }
    
    @CircuitBreaker(name = "policyService")
    public List<ClaimDTO> findClaims(String id) {
        checkPolicyOwnership(id);
        List<ClaimResponse> claims = policyClient.getClaims(id);
        return claimMapper.toDTOList(claims);
    }

    private void checkPolicyOwnership(String policyId) {
        String dni = securityService.getAuthDni();
        boolean authorized = policyClient.getPolicies(dni).stream()
            .anyMatch(policy -> policy.polizaId().equals(policyId));

        if (!authorized)
            throw new AccessDeniedException("You do not have permission to access this policy");
    }
    
}
