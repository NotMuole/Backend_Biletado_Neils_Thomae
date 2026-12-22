package de.muole.backend_biletado_neils_thomae.reservations.assets;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/api/v3/assets")
@RegisterRestClient(configKey = "assets")
public interface AssetsClient {

    @GET
    @Path("/health/live")
    AssetsLiveness getLiveness();
}