package com.example.demo.models;

import java.time.LocalDate;

public record ClaimDetailsDTO(String id, String status, String detail, LocalDate date) {
    
}
