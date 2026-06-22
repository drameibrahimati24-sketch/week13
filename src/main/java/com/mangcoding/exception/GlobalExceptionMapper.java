package com.mangcoding.exception;

import com.mangcoding.dto.ApiResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;

/**
 * Global catch-all exception mapper for unhandled exceptions.
 * Returns HTTP 500 with a structured error response.
 */
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    private static final Logger LOG = Logger.getLogger(GlobalExceptionMapper.class);

    @Override
    public Response toResponse(Exception exception) {
        LOG.errorf(exception, "Unhandled exception: %s", exception.getMessage());
        ApiResponse<Void> response = ApiResponse.error(
                "An unexpected error occurred. Please try again later.");
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(response).build();
    }
}
