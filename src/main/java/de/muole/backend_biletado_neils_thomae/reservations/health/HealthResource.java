package de.muole.backend_biletado_neils_thomae.reservations.health;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v4/reservations/health")
@Produces(MediaType.APPLICATION_JSON)
public class HealthResource {

    private final HealthService healthService;

    public HealthResource(HealthService healthService) {
        this.healthService = healthService;
    }

    @GET
    public Health getHealth() {
        return Health.of(getLiveness(), healthService.checkReadiness());
    }

    @GET
    @Path("/live")
    public HealthLiveness getLiveness() {
        return new HealthLiveness(true);
    }

    @GET
    @Path("/ready")
    public Response getReadiness() {
        HealthReadiness readiness = healthService.checkReadiness();
        Response.Status status = readiness.ready()
                ? Response.Status.OK
                : Response.Status.SERVICE_UNAVAILABLE;
        return Response.status(status).entity(readiness).build();
    }
}