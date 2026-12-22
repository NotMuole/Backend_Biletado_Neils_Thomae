package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import java.util.List;

public record ReservationCollection(List<ReservationResponse> reservations) {}