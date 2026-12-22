package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.HashMap;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, UUID> {

    public List<Reservation> findActive(UUID roomId, LocalDate before, LocalDate after) {
        StringBuilder query = new StringBuilder("deletedAt is null");
        Map<String, Object> parameters = new HashMap<>();

        if (roomId != null) {
            query.append(" and roomId = :roomId");
            parameters.put("roomId", roomId);
        }
        if (before != null) {
            query.append(" and startDate <= :before");
            parameters.put("before", before);
        }
        if (after != null) {
            query.append(" and endDate >= :after");
            parameters.put("after", after);
        }
        return list(query.toString(), parameters);
    }

    public List<Reservation> findActive() {
        return list("deletedAt is null");
    }

    public Optional<Reservation> findActiveById(UUID id) {
        return findByIdOptional(id)
                .filter(reservation -> reservation.getDeletedAt() == null);
    }
}