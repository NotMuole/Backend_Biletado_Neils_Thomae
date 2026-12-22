package de.muole.backend_biletado_neils_thomae.reservations.health;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/api/v4/reservations/health")
public class HealthResource {

    @GET
    @Path("/live")
    public HealthLiveness getLiveness() {
        return new HealthLiveness(true);
    }
}