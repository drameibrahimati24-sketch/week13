package com.mangcoding.exception;

import com.mangcoding.dto.ApiResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Global exception mapper for IllegalArgumentException.
 * Returns HTTP 400 with a structured error response.
 */
@Provider
public class IllegalArgumentExceptionMapper implements ExceptionMapper<IllegalArgumentException> {

    @Override
    public Response toResponse(IllegalArgumentException exception) {
        ApiResponse<Void> response = ApiResponse.error(
                exception.getMessage() != null ? exception.getMessage() : "Invalid argument");
        return Response.status(Response.Status.BAD_REQUEST).entity(response).build();
    }
}
