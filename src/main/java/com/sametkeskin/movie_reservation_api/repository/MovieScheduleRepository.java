package com.sametkeskin.movie_reservation_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.MovieSchedule;

public interface MovieScheduleRepository extends JpaRepository<MovieSchedule, UUID> {
    Optional<MovieSchedule> findByMovieScheduleId(UUID movieScheduleId);
}
