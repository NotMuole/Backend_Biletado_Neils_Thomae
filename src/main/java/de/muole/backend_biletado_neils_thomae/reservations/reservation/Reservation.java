package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    private UUID id;

    private String name;

    private String comment;

    @Column(name = "\"from\"")
    private LocalDate startDate;

    @Column(name = "\"to\"")
    private LocalDate endDate;

    @Column(name = "room_id")
    private UUID roomId;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getComment() {
        return comment;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }
}