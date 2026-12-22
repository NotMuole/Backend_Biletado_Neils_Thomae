package de.muole.backend_biletado_neils_thomae.reservations.assets;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AssetsRoom(UUID id, @JsonProperty("deleted_at") String deletedAt) {}