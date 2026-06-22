package com.mangcoding.exception;

import com.mangcoding.dto.ApiResponse;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Global exception mapper for NotFoundException.
 * Returns HTTP 404 with a structured error response.
 */
@Provider
public class NotFoundExceptionMapper implements ExceptionMapper<NotFoundException> {

    @Override
    public Response toResponse(NotFoundException exception) {
        ApiResponse<Void> response = ApiResponse.error(
                exception.getMessage() != null ? exception.getMessage() : "Resource not found");
        return Response.status(Response.Status.NOT_FOUND).entity(response).build();
    }
}
