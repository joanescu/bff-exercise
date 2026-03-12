package com.example.demo.mappers;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.models.PolicyDTO;
import com.example.demo.models.PolicyDetailsDTO;
import com.example.demo.models.PolicyMockResponse;

@Component
public class PolicyMapper {

    public PolicyDTO toDTO(PolicyMockResponse mockResponse) {
        return new PolicyDTO(mockResponse.polizaId(), mockResponse.descripcion());
    }

    public List<PolicyDTO> toDTOList(List<PolicyMockResponse> list) {
        return list.stream().map(response -> toDTO(response)).toList();
    }
    
    public PolicyDetailsDTO toDetailsDTO(PolicyMockResponse mockResponse, List<String> terms) {
        return new PolicyDetailsDTO(mockResponse.polizaId(), mockResponse.descripcion(), mockResponse.coberturas(), terms);
    }
}
