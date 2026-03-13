package com.example.demo.models;

import java.util.List;

public record PolicyDetailsDTO(String id, String summary, List<String> coverages, List<String> terms) {
    public PolicyDetailsDTO {
        terms = terms == null ? List.of() : List.copyOf(terms);
    }
}
