package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.PolicyDTO;
import com.example.demo.models.PolicyDetailsDTO;
import com.example.demo.models.ClaimDTO;
import com.example.demo.service.PolicyService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/api/v1/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<PolicyDTO>>> findAll() {
        List<PolicyDTO> policies = policyService.findAll();

        List<EntityModel<PolicyDTO>> policyResources = policies.stream()
            .map(policy -> 
                EntityModel.of(policy, linkTo(methodOn(PolicyController.class)
                    .findDetails(policy.id())).withSelfRel()))
            .toList();

        CollectionModel<EntityModel<PolicyDTO>> collectionModel = 
            CollectionModel.of(policyResources, linkTo(methodOn(PolicyController.class)
                .findAll()).withSelfRel());

        return ResponseEntity.ofNullable(collectionModel);
    }

    @GetMapping("/{policyId}")
    public ResponseEntity<EntityModel<PolicyDetailsDTO>> findDetails(@PathVariable String policyId) {
        PolicyDetailsDTO poliza = policyService.findDetails(policyId);

        EntityModel<PolicyDetailsDTO> policyResource = EntityModel.of(poliza);
        policyResource.add(linkTo(methodOn(PolicyController.class).findDetails(policyId)).withSelfRel());
        policyResource.add(linkTo(methodOn(PolicyController.class).findClaims(policyId)).withRel("claims"));
        
        return ResponseEntity.ofNullable(policyResource);
    }
    
    @GetMapping("/{policyId}/claims")
    public ResponseEntity<CollectionModel<EntityModel<ClaimDTO>>> findClaims(@PathVariable String policyId) {
        List<ClaimDTO> claims = policyService.findClaims(policyId);

        List<EntityModel<ClaimDTO>> claimResources = claims.stream()
            .map(claim -> 
                EntityModel.of(claim, linkTo(methodOn(ClaimController.class)
                    .findDetails(claim.id())).withSelfRel()))
            .toList();

        CollectionModel<EntityModel<ClaimDTO>> collectionModel = 
            CollectionModel.of(claimResources, linkTo(methodOn(PolicyController.class)
                .findClaims(policyId)).withSelfRel());

        return ResponseEntity.ofNullable(collectionModel);
    }
    
}
