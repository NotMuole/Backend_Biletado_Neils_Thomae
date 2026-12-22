package de.muole.backend_biletado_neils_thomae.reservations.error;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

public class ApiExceptionMapper {

    private static final Logger LOG = Logger.getLogger(ApiExceptionMapper.class);

    @ServerExceptionMapper
    public Response mapApiException(ApiException exception) {
        LOG.debugf("Request rejected: %s (%s)", exception.getMessage(), exception.getCode());
        return Response.status(exception.getStatus())
                .type(MediaType.APPLICATION_JSON)
                .entity(ErrorContainer.of(exception.getCode(), exception.getMessage()))
                .build();
    }
}