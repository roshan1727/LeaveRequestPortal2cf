package com.example.application1.filter;

import com.example.application1.dto.ExceptionDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.core5.http.HttpStatus;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ExceptionHandlerFilter for Cloud Foundry Java environments.
 * Handles uncaught exceptions and returns a JSON error response.
 */
public class ExceptionHandlerFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException {
        try {
            super.doFilter(request, response, chain);
        } catch (Exception e) {
            Throwable cause = e;
            while (cause.getCause() != null && cause.getCause() != cause) {
                cause = cause.getCause();
            }
            String errorMsg = cause.getMessage();
            ExceptionDto errorDto = new ExceptionDto(errorMsg);
            String json = new ObjectMapper().writeValueAsString(errorDto);
            response.setStatus(HttpStatus.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("application/json");
            response.getWriter().write(json);
        }
    }
}