package com.sametkeskin.movie_reservation_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.Theater;

public interface TheaterRepository extends JpaRepository<Theater, UUID> {
    Optional<Theater> findByTheaterId(UUID theaterId);

    Optional<Theater> findByTheaterName(String theaterName);

    Optional<Theater> findByTheaterAddress(String theaterAddress);

    Optional<Theater> findByTheaterCity(String theaterCity);

    boolean existsByTheaterId(UUID theaterId);

}
