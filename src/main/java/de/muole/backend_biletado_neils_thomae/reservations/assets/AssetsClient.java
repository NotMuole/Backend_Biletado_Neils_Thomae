package de.muole.backend_biletado_neils_thomae.reservations.assets;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import java.util.UUID;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/api/v3/assets")
@RegisterRestClient(configKey = "assets")
public interface AssetsClient {

    @GET
    @Path("/health/live")
    AssetsLiveness getLiveness();

    @GET
    @Path("/rooms/{id}")
    AssetsRoom getRoom(@PathParam("id") UUID id);
}