package com.example.demo.mappers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.models.ClaimDTO;
import com.example.demo.models.ClaimDetailsDTO;
import com.example.demo.models.ClaimMockResponse;

@Component
public class ClaimMapper {
    
    public ClaimDTO toDTO(ClaimMockResponse mockResponse) {
        return new ClaimDTO(mockResponse.siniestroId(), mockResponse.estado());
    }

    public List<ClaimDTO> toDTOList(List<ClaimMockResponse> mockResponse) {
        return mockResponse.stream().map(response -> toDTO(response)).toList();
    }

    public ClaimDetailsDTO toDetailsDTO(ClaimMockResponse mockResponse) {
        LocalDate date = LocalDate.parse(mockResponse.fecha());
        return new ClaimDetailsDTO(mockResponse.siniestroId(), mockResponse.estado(), mockResponse.descripcion(), date);
    }
}
