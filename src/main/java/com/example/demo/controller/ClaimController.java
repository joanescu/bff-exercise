package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.ClaimDetailsDTO;
import com.example.demo.service.ClaimService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.EntityModel;


@RestController
@RequestMapping("/api/v1/claims")
@RequiredArgsConstructor
public class ClaimController {
    
    private final ClaimService claimService;

    @GetMapping("/{claimId}")
    public ResponseEntity<EntityModel<ClaimDetailsDTO>> findDetails(@PathVariable String claimId) {
        ClaimDetailsDTO claim = claimService.findDetails(claimId);

        EntityModel<ClaimDetailsDTO> claimResource = EntityModel.of(claim);
        claimResource.add(linkTo(methodOn(ClaimController.class).findDetails(claimId)).withSelfRel());

        return ResponseEntity.ofNullable(claimResource);
    }
    
}
