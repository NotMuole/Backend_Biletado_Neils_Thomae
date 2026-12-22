package de.muole.backend_biletado_neils_thomae.reservations.status;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.security.Authenticated;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.util.List;

@Path("/api/v4/reservations/status")
public class StatusResource {

    public record ApiStatus(
            List<String> authors,
            @JsonProperty("api_version") String apiVersion) {}

    @GET
    public ApiStatus getStatus() {
        return new ApiStatus(List.of("Luca Neils", "Christian Thomae"), "4.1.1");
    }

    @GET
    @Path("/auth")
    @Authenticated
    public void checkAuthentication() {}
}