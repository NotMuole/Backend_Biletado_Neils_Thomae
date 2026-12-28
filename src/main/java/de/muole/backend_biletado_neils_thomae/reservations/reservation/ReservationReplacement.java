package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import com.fasterxml.jackson.annotation.JsonProperty;
import de.muole.backend_biletado_neils_thomae.reservations.json.NonNullStringDeserializer;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.annotation.JsonDeserialize;

public record ReservationReplacement(
        @NotNull @Pattern(regexp = ReservationPatterns.SINGLE_LINE) String name,
        @JsonDeserialize(using = NonNullStringDeserializer.class)
        @Size(max = 2048) @Pattern(regexp = ReservationPatterns.MULTI_LINE) String comment,
        @NotNull LocalDate from,
        @NotNull LocalDate to,
        @NotNull @JsonProperty("room_id") UUID roomId,
        @JsonProperty("deleted_at") JsonNode deletedAt) {

    public boolean isRestoreRequested() {
        return deletedAt != null && deletedAt.isNull();
    }

    public boolean hasInvalidDeletedAt() {
        return deletedAt != null && !deletedAt.isNull();
    }

    public ReservationRequest toRequest() {
        return new ReservationRequest(name, comment, from, to, roomId);
    }
}