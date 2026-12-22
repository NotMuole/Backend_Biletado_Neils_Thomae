package de.muole.backend_biletado_neils_thomae.reservations.assets;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.ServiceUnavailableException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.UUID;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class RoomService {

    private static final Logger LOG = Logger.getLogger(RoomService.class);

    private final AssetsClient assetsClient;

    public RoomService(@RestClient AssetsClient assetsClient) {
        this.assetsClient = assetsClient;
    }

    public boolean exists(UUID roomId) {
        try {
            return assetsClient.getRoom(roomId).deletedAt() == null;
        } catch (WebApplicationException e) {
            if (e.getResponse().getStatus() == Response.Status.NOT_FOUND.getStatusCode()) {
                return false;
            }
            throw unavailable(e);
        } catch (ProcessingException e) {
            throw unavailable(e);
        }
    }

    private static ServiceUnavailableException unavailable(Exception cause) {
        LOG.error("Room could not be checked via the assets service", cause);
        return new ServiceUnavailableException();
    }
}