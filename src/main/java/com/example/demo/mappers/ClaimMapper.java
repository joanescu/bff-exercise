package com.example.demo.mappers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.models.ClaimDTO;
import com.example.demo.models.ClaimDetailsDTO;
import com.example.demo.models.ClaimResponse;

@Component
public class ClaimMapper {
    
    public ClaimDTO toDTO(ClaimResponse response) {
        return new ClaimDTO(response.siniestroId(), response.estado());
    }

    public List<ClaimDTO> toDTOList(List<ClaimResponse> response) {
        return response.stream().map(claim -> toDTO(claim)).toList();
    }

    public ClaimDetailsDTO toDetailsDTO(ClaimResponse response) {
        LocalDate date = LocalDate.parse(response.fecha());
        return new ClaimDetailsDTO(response.siniestroId(), response.estado(), response.descripcion(), date);
    }
}
