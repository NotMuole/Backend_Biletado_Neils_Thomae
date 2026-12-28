package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, UUID> {

    public List<Reservation> search(boolean includeDeleted, UUID roomId, LocalDate before, LocalDate after) {
        List<String> conditions = new ArrayList<>();
        Map<String, Object> parameters = new HashMap<>();

        if (!includeDeleted) {
            conditions.add("deletedAt is null");
        }
        if (roomId != null) {
            conditions.add("roomId = :roomId");
            parameters.put("roomId", roomId);
        }
        if (before != null) {
            conditions.add("startDate <= :before");
            parameters.put("before", before);
        }
        if (after != null) {
            conditions.add("endDate >= :after");
            parameters.put("after", after);
        }
        return list(String.join(" and ", conditions), parameters);
    }

    public Optional<Reservation> findActiveById(UUID id) {
        return findByIdOptional(id)
                .filter(reservation -> reservation.getDeletedAt() == null);
    }

    public List<Reservation> findOverlapping(UUID roomId, LocalDate startDate, LocalDate endDate) {
        return list(
                "roomId = :roomId and deletedAt is null and startDate < :endDate and endDate > :startDate",
                Map.of("roomId", roomId, "startDate", startDate, "endDate", endDate));
    }

    /**
     * Blocks other bookings of the same room until the current transaction ends.
     * Works across multiple instances of the service, because the lock is held by PostgreSQL.
     */
    public void lockRoom(UUID roomId) {
        getEntityManager()
                .createNativeQuery("select 1 from pg_advisory_xact_lock(hashtextextended(:roomId, 0))")
                .setParameter("roomId", roomId.toString())
                .getSingleResult();
    }
}