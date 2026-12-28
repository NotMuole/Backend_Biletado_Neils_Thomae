package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import de.muole.backend_biletado_neils_thomae.reservations.error.ApiException;
import de.muole.backend_biletado_neils_thomae.reservations.error.ErrorCode;
import de.muole.backend_biletado_neils_thomae.reservations.assets.RoomService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.NotFoundException;
import java.time.Instant;
import java.util.UUID;
import java.util.Optional;

@ApplicationScoped
public class ReservationService {

    private final ReservationRepository repository;
    private final RoomService roomService;

    public ReservationService(ReservationRepository repository, RoomService roomService) {
        this.repository = repository;
        this.roomService = roomService;
    }

    @Transactional
    public Reservation create(ReservationRequest request) {
        requireValidDateRange(request);
        requireExistingRoom(request.roomId());
        repository.lockRoom(request.roomId());

        Reservation reservation = new Reservation(UUID.randomUUID());
        requireNoOverlap(request, reservation.getId());
        applyRequest(reservation, request);
        repository.persist(reservation);
        return reservation;
    }

    private void applyRequest(Reservation reservation, ReservationRequest request) {
        reservation.setName(request.name());
        reservation.setComment(request.comment());
        reservation.setStartDate(request.from());
        reservation.setEndDate(request.to());
        reservation.setRoomId(request.roomId());
    }

    private void requireValidDateRange(ReservationRequest request) {
        if (!request.from().isBefore(request.to())) {
            throw new ApiException(
                    Response.Status.BAD_REQUEST,
                    ErrorCode.INVALID_DATE_RANGE,
                    "`from` must be strictly before `to`.");
        }
    }

    private void requireExistingRoom(UUID roomId) {
        if (!roomService.exists(roomId)) {
            throw new ApiException(
                    Response.Status.BAD_REQUEST,
                    ErrorCode.ROOM_NOT_FOUND,
                    "The room `" + roomId + "` does not exist.");
        }
    }

    private void requireNoOverlap(ReservationRequest request, UUID ownId) {
        repository.findOverlapping(request.roomId(), request.from(), request.to()).stream()
                .filter(existing -> !existing.getId().equals(ownId))
                .findFirst()
                .ifPresent(existing -> {
                    throw new ApiException(
                            Response.Status.CONFLICT,
                            ErrorCode.OVERLAPPING_RESERVATION,
                            "The room `" + existing.getRoomId() + "` is already reserved from `"
                                    + existing.getStartDate() + "` to `" + existing.getEndDate() + "`.");
                });
    }

    @Transactional
    public void delete(UUID id, boolean permanent, String ifMatch) {
        Reservation reservation = repository.findByIdOptional(id)
                .orElseThrow(NotFoundException::new);
        if (!permanent && reservation.getDeletedAt() != null) {
            throw new NotFoundException();
        }
        requireMatchingEtag(ifMatch, reservation);

        if (permanent) {
            repository.delete(reservation);
        } else {
            reservation.setDeletedAt(Instant.now());
        }
    }

    @Transactional
    public ReplacementResult replace(UUID id, ReservationReplacement replacement, String ifMatch) {
        ReservationRequest request = replacement.toRequest();
        requireValidDeletedAt(replacement);
        requireValidDateRange(request);
        requireExistingRoom(request.roomId());
        repository.lockRoom(request.roomId());

        Optional<Reservation> existing = repository.findByIdOptional(id);
        requireMatchingEtag(ifMatch, existing.orElse(null));
        existing.ifPresent(reservation -> requireActiveOrRestored(reservation, replacement));
        requireNoOverlap(request, id);

        Reservation reservation = existing.orElseGet(() -> new Reservation(id));
        applyRequest(reservation, request);
        reservation.setDeletedAt(null);
        repository.persist(reservation);
        return new ReplacementResult(reservation, existing.isEmpty());
    }

    private void requireValidDeletedAt(ReservationReplacement replacement) {
        if (replacement.hasInvalidDeletedAt()) {
            throw new ApiException(
                    Response.Status.BAD_REQUEST,
                    ErrorCode.SCHEMA_VIOLATION,
                    "`deleted_at` must be null or omitted.");
        }
    }

    private void requireActiveOrRestored(Reservation reservation, ReservationReplacement replacement) {
        if (reservation.getDeletedAt() != null && !replacement.isRestoreRequested()) {
            throw new ApiException(
                    Response.Status.CONFLICT,
                    ErrorCode.DELETED_RESERVATION,
                    "The reservation `" + reservation.getId() + "` is deleted. Set `deleted_at: null` to restore it.");
        }
    }

    private void requireMatchingEtag(String ifMatch, Reservation reservation) {
        if (ifMatch != null && !ReservationEtag.matches(ifMatch, reservation)) {
            throw new ApiException(
                    Response.Status.PRECONDITION_FAILED,
                    ErrorCode.ETAG_MISMATCH,
                    "The given `If-Match` header does not match the current `ETag` of the reservation.");
        }
    }

}