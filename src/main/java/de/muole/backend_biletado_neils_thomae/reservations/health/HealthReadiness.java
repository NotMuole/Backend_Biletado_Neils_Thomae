package de.muole.backend_biletado_neils_thomae.reservations.health;

import de.muole.backend_biletado_neils_thomae.reservations.assets.AssetsLiveness;
import java.util.Map;

public record HealthReadiness(
        boolean ready,
        Map<String, DatabaseStatus> databases,
        AssetsLiveness assets) {

    public record DatabaseStatus(boolean connected) {}

    public static HealthReadiness of(boolean databaseConnected, boolean assetsLive) {
        return new HealthReadiness(
                databaseConnected && assetsLive,
                Map.of("reservations", new DatabaseStatus(databaseConnected)),
                new AssetsLiveness(assetsLive));
    }
}