package com.sametkeskin.movie_reservation_api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.Screen;
import com.sametkeskin.movie_reservation_api.model.Theater;

import java.util.Optional;
import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, UUID> {
    Optional<Screen> findByScreenId(UUID screenId);

    List<Screen> findByTheater(Theater theater);

    boolean existsByScreenNameAndTheater(String screenName, Theater theater);
}
