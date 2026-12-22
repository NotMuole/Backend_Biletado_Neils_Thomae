package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.UUID;

public record ReservationRequest(
        @NotNull @Pattern(regexp = ReservationPatterns.SINGLE_LINE) String name,
        @Size(max = 2048) @Pattern(regexp = ReservationPatterns.MULTI_LINE) String comment,
        @NotNull LocalDate from,
        @NotNull LocalDate to,
        @NotNull @JsonProperty("room_id") UUID roomId) {}