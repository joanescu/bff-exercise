package com.example.demo.client;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.models.ClaimResponse;

@FeignClient(name = "claim-service", url = "${services.policy.url}")
public interface ClaimClient {

    @Cacheable("claim_details")
    @GetMapping("/siniestros/{id}")
    public ClaimResponse getClaim(@PathVariable String id);
}
