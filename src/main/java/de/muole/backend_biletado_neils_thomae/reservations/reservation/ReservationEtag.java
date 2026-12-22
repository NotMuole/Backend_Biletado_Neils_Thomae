package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.ws.rs.core.EntityTag;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.UUID;

final class ReservationEtag {

    private ReservationEtag() {}

    static EntityTag of(Reservation reservation) {
        String content = ReservationResponse.of(reservation).toString();
        UUID hash = UUID.nameUUIDFromBytes(content.getBytes(StandardCharsets.UTF_8));
        return new EntityTag(hash.toString());
    }

    static boolean matches(String ifMatch, Reservation reservation) {
        if (reservation == null) {
            return false;
        }
        String current = "\"" + of(reservation).getValue() + "\"";
        return Arrays.stream(ifMatch.split(","))
                .map(String::trim)
                .anyMatch(value -> value.equals("*") || value.equals(current));
    }
}