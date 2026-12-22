package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Reservation create(ReservationRequest request) {
        Reservation reservation = new Reservation();
        reservation.setName(request.name());
        reservation.setComment(request.comment());
        reservation.setStartDate(request.from());
        reservation.setEndDate(request.to());
        reservation.setRoomId(request.roomId());
        repository.persist(reservation);
        return reservation;
    }
}