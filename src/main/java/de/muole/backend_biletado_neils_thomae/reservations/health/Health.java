package de.muole.backend_biletado_neils_thomae.reservations.health;

import de.muole.backend_biletado_neils_thomae.reservations.assets.AssetsLiveness;
import java.util.Map;

public record Health(
        boolean live,
        boolean ready,
        Map<String, HealthReadiness.DatabaseStatus> databases,
        AssetsLiveness assets) {

    public static Health of(HealthLiveness liveness, HealthReadiness readiness) {
        return new Health(
                liveness.live(),
                readiness.ready(),
                readiness.databases(),
                readiness.assets());
    }
}