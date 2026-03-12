package com.example.demo.config.security;

import java.util.Map;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ResourceOwnerInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String authDni = SecurityContextHolder.getContext().getAuthentication().getName();
        Map<String, String> pathVarialbles = (Map<String, String>) request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);

        if (pathVarialbles != null && pathVarialbles.containsKey("id")) {
            String resourceId = pathVarialbles.get("id");

            if (!resourceId.contains(authDni)) {
                throw new AccessDeniedException("User does not own resource with ID: " + resourceId);
            }
        }

        return true;
    }
}
