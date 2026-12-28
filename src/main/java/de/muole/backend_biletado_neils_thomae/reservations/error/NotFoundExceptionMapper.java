package de.muole.backend_biletado_neils_thomae.reservations.error;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

public class NotFoundExceptionMapper {

    @ServerExceptionMapper
    public Response mapNotFound(NotFoundException exception) {
        if (isUnreadableParameter(exception)) {
            return error(
                    Response.Status.BAD_REQUEST,
                    ErrorCode.SCHEMA_VIOLATION,
                    "A path or query parameter has an invalid format.");
        }
        return error(Response.Status.NOT_FOUND, ErrorCode.NOT_FOUND, "The requested resource was not found.");
    }

    /** Quarkus reports parameters it cannot convert, e.g. an invalid UUID, as "not found" with a cause. */
    private static boolean isUnreadableParameter(NotFoundException exception) {
        return exception.getCause() != null;
    }

    private static Response error(Response.Status status, ErrorCode code, String message) {
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(ErrorContainer.of(code, message))
                .build();
    }
}
