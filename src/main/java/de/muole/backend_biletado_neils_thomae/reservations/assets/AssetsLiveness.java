package de.muole.backend_biletado_neils_thomae.reservations.assets;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AssetsLiveness(boolean live) {}