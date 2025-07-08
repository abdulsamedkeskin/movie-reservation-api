package com.sametkeskin.movie_reservation_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.Screen;
import com.sametkeskin.movie_reservation_api.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, UUID> {
    Optional<Seat> findBySeatId(UUID seatId);

    boolean existsBySeatRowAndSeatNumberAndScreen(char seatRow, Integer seatNumber, Screen screen);
}
