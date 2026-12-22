package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.util.List;

@Path("/api/v4/reservations/public-reservations")
public class PublicReservationResource {

    private final ReservationRepository repository;

    public PublicReservationResource(ReservationRepository repository) {
        this.repository = repository;
    }

    @GET
    public ReservationCollection getReservations() {
        List<ReservationResponse> reservations = repository.findActive().stream()
                .map(ReservationResponse::of)
                .toList();
        return new ReservationCollection(reservations);
    }
}