package com.sametkeskin.movie_reservation_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    Optional<Ticket> findByTicketId(UUID ticketId);
}
