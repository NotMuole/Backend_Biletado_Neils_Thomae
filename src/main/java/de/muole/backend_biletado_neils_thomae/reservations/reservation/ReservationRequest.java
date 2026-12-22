package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.UUID;

public record ReservationRequest(
        String name,
        String comment,
        LocalDate from,
        LocalDate to,
        @JsonProperty("room_id") UUID roomId) {}