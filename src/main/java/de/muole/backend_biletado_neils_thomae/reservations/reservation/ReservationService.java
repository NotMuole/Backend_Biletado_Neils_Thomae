package de.muole.backend_biletado_neils_thomae.reservations.reservation;
import de.muole.backend_biletado_neils_thomae.reservations.error.ApiException;
import de.muole.backend_biletado_neils_thomae.reservations.error.ErrorCode;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Reservation create(ReservationRequest request) {
        requireValidDateRange(request);
        Reservation reservation = new Reservation();
        reservation.setName(request.name());
        reservation.setComment(request.comment());
        reservation.setStartDate(request.from());
        reservation.setEndDate(request.to());
        reservation.setRoomId(request.roomId());
        repository.persist(reservation);
        return reservation;
    }

    private void requireValidDateRange(ReservationRequest request) {
        if (!request.from().isBefore(request.to())) {
            throw new ApiException(
                    Response.Status.BAD_REQUEST,
                    ErrorCode.INVALID_DATE_RANGE,
                    "`from` must be strictly before `to`.");
        }
    }
}