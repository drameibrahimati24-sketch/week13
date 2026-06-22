package com.mangcoding.exception;

import com.mangcoding.dto.ApiResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Global exception mapper for ConstraintViolationException (validation errors).
 * Returns HTTP 400 with a structured error response.
 */
@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        Map<String, List<String>> errors = new HashMap<>();

        for (ConstraintViolation<?> violation : exception.getConstraintViolations()) {
            // Extract field name from property path
            String path = violation.getPropertyPath().toString();
            String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;

            errors.computeIfAbsent(field, k -> new ArrayList<>())
                  .add(violation.getMessage());
        }

        ApiResponse<Void> response = ApiResponse.error("Validation failed", errors);
        return Response.status(Response.Status.BAD_REQUEST).entity(response).build();
    }
}
