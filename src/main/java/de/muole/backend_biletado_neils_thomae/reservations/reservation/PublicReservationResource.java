package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import java.time.LocalDate;
import java.util.UUID;
import java.util.List;

@Path("/api/v4/reservations/public-reservations")
public class PublicReservationResource {

    private final ReservationRepository repository;

    public PublicReservationResource(ReservationRepository repository) {
        this.repository = repository;
    }

    @GET
    public ReservationCollection getReservations(
            @QueryParam("room_id") UUID roomId,
            @QueryParam("before") LocalDate before,
            @QueryParam("after") LocalDate after) {
        List<ReservationResponse> reservations = repository.search(false, roomId, before, after).stream()
                .map(ReservationResponse::of)
                .toList();
        return new ReservationCollection(reservations);
    }

    @GET
    @Path("/{id}")
    public ReservationResponse getReservation(@PathParam("id") UUID id) {
        return repository.findActiveById(id)
                .map(ReservationResponse::of)
                .orElseThrow(NotFoundException::new);
    }
}