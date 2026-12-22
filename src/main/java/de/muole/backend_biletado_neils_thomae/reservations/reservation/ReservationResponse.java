package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReservationResponse(
        UUID id,
        String name,
        String comment,
        LocalDate from,
        LocalDate to,
        @JsonProperty("room_id") UUID roomId,
        @JsonProperty("deleted_at") Instant deletedAt) {

    public static ReservationResponse of(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getName(),
                reservation.getComment(),
                reservation.getStartDate(),
                reservation.getEndDate(),
                reservation.getRoomId(),
                reservation.getDeletedAt());
    }
}