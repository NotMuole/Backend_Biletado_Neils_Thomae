package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.UUID;
import de.muole.backend_biletado_neils_thomae.reservations.json.NonNullStringDeserializer;
import tools.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(using = NonNullStringDeserializer.class)
@Size(max = 2048) @Pattern(regexp = ReservationPatterns.MULTI_LINE) String comment,
        @NotNull LocalDate from,
        @NotNull LocalDate to,
        @NotNull @JsonProperty("room_id") UUID roomId) {}