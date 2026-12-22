package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import io.quarkus.security.Authenticated;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Path("/api/v4/reservations/reservations")
@Authenticated
public class ReservationResource {

    private final ReservationRepository repository;

    public ReservationResource(ReservationRepository repository) {
        this.repository = repository;
    }

    @GET
    public ReservationCollection getReservations(
            @QueryParam("include_deleted") boolean includeDeleted,
            @QueryParam("room_id") UUID roomId,
            @QueryParam("before") LocalDate before,
            @QueryParam("after") LocalDate after) {
        List<ReservationResponse> reservations = repository.search(includeDeleted, roomId, before, after).stream()
                .map(ReservationResponse::of)
                .toList();
        return new ReservationCollection(reservations);
    }

    @GET
    @Path("/{id}")
    public ReservationResponse getReservation(@PathParam("id") UUID id) {
        return repository.findByIdOptional(id)
                .map(ReservationResponse::of)
                .orElseThrow(NotFoundException::new);
    }
}