package com.example.demo.models;

import java.util.List;

public record PolicyResponse(String polizaId, String descripcion, List<String> coberturas) {
    
}
