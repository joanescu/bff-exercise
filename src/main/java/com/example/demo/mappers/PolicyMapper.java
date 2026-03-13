package com.example.demo.mappers;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.models.PolicyDTO;
import com.example.demo.models.PolicyDetailsDTO;
import com.example.demo.models.PolicyResponse;

@Component
public class PolicyMapper {

    public PolicyDTO toDTO(PolicyResponse response) {
        return new PolicyDTO(response.polizaId(), response.descripcion());
    }

    public List<PolicyDTO> toDTOList(List<PolicyResponse> response) {
        return response.stream().map(policy -> toDTO(policy)).toList();
    }
    
    public PolicyDetailsDTO toDetailsDTO(PolicyResponse response, List<String> terms) {
        return new PolicyDetailsDTO(response.polizaId(), response.descripcion(), response.coberturas(), terms);
    }
}
