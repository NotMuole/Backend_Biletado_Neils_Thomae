package de.muole.backend_biletado_neils_thomae.reservations.error;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.exc.MismatchedInputException;

public class JsonExceptionMapper {

    @ServerExceptionMapper
    public Response mapSchemaViolation(MismatchedInputException exception) {
        return badRequest(ErrorCode.SCHEMA_VIOLATION, "The request body does not match the required schema.");
    }

    @ServerExceptionMapper
    public Response mapInvalidJson(WebApplicationException exception) {
        if (exception.getCause() instanceof JacksonException) {
            return badRequest(ErrorCode.INVALID_JSON, "The request body could not be parsed as JSON.");
        }
        return exception.getResponse();
    }

    private static Response badRequest(ErrorCode code, String message) {
        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(ErrorContainer.of(code, message))
                .build();
    }
}