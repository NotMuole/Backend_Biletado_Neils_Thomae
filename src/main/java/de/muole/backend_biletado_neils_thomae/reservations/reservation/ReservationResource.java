package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import de.muole.backend_biletado_neils_thomae.reservations.audit.AuditLogger;
import de.muole.backend_biletado_neils_thomae.reservations.audit.WriteOperation;

import io.quarkus.security.Authenticated;
import java.net.URI;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Path("/api/v4/reservations/reservations")
@Authenticated
@Produces(MediaType.APPLICATION_JSON)
public class ReservationResource {

    private final ReservationRepository repository;
    private final ReservationService service;
    private final AuditLogger auditLogger;

    public ReservationResource(
            ReservationRepository repository, ReservationService service, AuditLogger auditLogger) {
        this.repository = repository;
        this.service = service;
        this.auditLogger = auditLogger;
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
    public Response getReservation(@PathParam("id") UUID id) {
        Reservation reservation = repository.findByIdOptional(id)
                .orElseThrow(NotFoundException::new);
        return Response.ok(ReservationResponse.of(reservation))
                .tag(ReservationEtag.of(reservation))
                .build();
    }

    @POST
    public Response createReservation(@NotNull @Valid ReservationRequest request, @Context UriInfo uriInfo) {
        Reservation reservation = service.create(request);
        auditLogger.logReservation(WriteOperation.CREATE, reservation.getId());
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(reservation.getId().toString())
                .build();
        return Response.created(location)
                .entity(ReservationResponse.of(reservation))
                .tag(ReservationEtag.of(reservation))
                .build();
    }

    @DELETE
    @Path("/{id}")
    public void deleteReservation(
            @PathParam("id") UUID id,
            @QueryParam("permanent") boolean permanent,
            @HeaderParam(HttpHeaders.IF_MATCH) String ifMatch) {
        service.delete(id, permanent, ifMatch);
        auditLogger.logReservation(permanent ? WriteOperation.DELETE_PERMANENTLY : WriteOperation.DELETE, id);
    }

    @PUT
    @Path("/{id}")
    public Response replaceReservation(
            @PathParam("id") UUID id,
            @HeaderParam(HttpHeaders.IF_MATCH) String ifMatch,
            @NotNull @Valid ReservationReplacement replacement,
            @Context UriInfo uriInfo) {
        ReplacementResult result = service.replace(id, replacement, ifMatch);
        auditLogger.logReservation(result.created() ? WriteOperation.CREATE : WriteOperation.REPLACE, id);
        Response.ResponseBuilder response = result.created()
                ? Response.created(uriInfo.getAbsolutePath())
                : Response.ok();
        return response.entity(ReservationResponse.of(result.reservation()))
                .tag(ReservationEtag.of(result.reservation()))
                .build();
    }

}