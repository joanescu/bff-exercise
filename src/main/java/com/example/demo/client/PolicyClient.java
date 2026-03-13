package com.example.demo.client;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.models.ClaimResponse;
import com.example.demo.models.PolicyResponse;

@FeignClient(name = "policy-service", url = "${services.policy.url}")
public interface PolicyClient {
   
    @Cacheable("policies")
    @GetMapping("/polizas")
    List<PolicyResponse> getPolicies(@RequestParam String dni);

    @Cacheable("policy_details")
    @GetMapping("/polizas/{id}")
    PolicyResponse getPolicy(@PathVariable String id);

    @Cacheable("policy_terms")
    @GetMapping("/polizas/{id}/condiciones")
    List<String> getTerms(@PathVariable String id);

    @Cacheable("policy_claims")
    @GetMapping("/polizas/{id}/siniestros")
    List<ClaimResponse> getClaims(@PathVariable String id);
    
}
