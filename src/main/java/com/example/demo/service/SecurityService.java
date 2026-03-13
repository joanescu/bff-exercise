package com.example.demo.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SecurityService {
    
    public String getAuthDni() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
