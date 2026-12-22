package de.muole.backend_biletado_neils_thomae.reservations.health;

import de.muole.backend_biletado_neils_thomae.reservations.assets.AssetsClient;
import jakarta.enterprise.context.ApplicationScoped;
import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class HealthService {

    private static final Logger LOG = Logger.getLogger(HealthService.class);
    private static final int DATABASE_TIMEOUT_SECONDS = 2;

    private final DataSource dataSource;
    private final AssetsClient assetsClient;

    public HealthService(DataSource dataSource, @RestClient AssetsClient assetsClient) {
        this.dataSource = dataSource;
        this.assetsClient = assetsClient;
    }

    public HealthReadiness checkReadiness() {
        return HealthReadiness.of(isDatabaseConnected(), isAssetsLive());
    }

    private boolean isDatabaseConnected() {
        try (Connection connection = dataSource.getConnection()) {
            return connection.isValid(DATABASE_TIMEOUT_SECONDS);
        } catch (SQLException e) {
            LOG.warn("Database is not reachable", e);
            return false;
        }
    }

    private boolean isAssetsLive() {
        try {
            return assetsClient.getLiveness().live();
        } catch (RuntimeException e) {
            LOG.warn("Assets service is not reachable", e);
            return false;
        }
    }
}