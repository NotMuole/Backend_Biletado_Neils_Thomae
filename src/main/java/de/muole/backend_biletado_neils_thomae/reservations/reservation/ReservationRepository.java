package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, UUID> {

    public List<Reservation> findActive() {
        return list("deletedAt is null");
    }

    public Optional<Reservation> findActiveById(UUID id) {
        return findByIdOptional(id)
                .filter(reservation -> reservation.getDeletedAt() == null);
    }
}