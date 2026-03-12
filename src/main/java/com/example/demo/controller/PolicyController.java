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
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;

    @GetMapping({"", "/"})
    public ResponseEntity<CollectionModel<EntityModel<PolicyDTO>>> findAll(Authentication authentication) {
        String dni = authentication.getName();
        List<PolicyDTO> policies = policyService.findAllByDNI(dni);

        List<EntityModel<PolicyDTO>> policyResources = policies.stream()
            .map(policy -> 
                EntityModel.of(policy, linkTo(methodOn(PolicyController.class)
                    .findDetails(policy.id(), authentication)).withSelfRel()))
            .toList();

        CollectionModel<EntityModel<PolicyDTO>> collectionModel = 
            CollectionModel.of(policyResources, linkTo(methodOn(PolicyController.class)
                .findAll(authentication)).withSelfRel());

        return ResponseEntity.ofNullable(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<PolicyDetailsDTO>> findDetails(@PathVariable String id, 
            Authentication authentication) {
        PolicyDetailsDTO poliza = policyService.findDetails(id);

        EntityModel<PolicyDetailsDTO> policyResource = EntityModel.of(poliza);
        policyResource.add(linkTo(methodOn(PolicyController.class).findDetails(id, authentication)).withSelfRel());
        policyResource.add(linkTo(methodOn(PolicyController.class).findClaims(id, authentication)).withRel("claims"));
        
        return ResponseEntity.ofNullable(policyResource);
    }
    
    @GetMapping("/{id}/claims")
    public ResponseEntity<CollectionModel<EntityModel<ClaimDTO>>> findClaims(@PathVariable String id, 
            Authentication authentication) {
        List<ClaimDTO> claims = policyService.findClaims(id);

        List<EntityModel<ClaimDTO>> claimResources = claims.stream()
            .map(claim -> 
                EntityModel.of(claim, linkTo(methodOn(ClaimController.class)
                    .findDetails(claim.id(), authentication)).withSelfRel()))
            .toList();

        CollectionModel<EntityModel<ClaimDTO>> collectionModel = 
            CollectionModel.of(claimResources, linkTo(methodOn(PolicyController.class)
                .findClaims(id, authentication)).withSelfRel());

        return ResponseEntity.ofNullable(collectionModel);
    }
    
}
