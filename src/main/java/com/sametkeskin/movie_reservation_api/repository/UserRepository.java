package com.sametkeskin.movie_reservation_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.movie_reservation_api.model.User;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUserId(UUID userId);

    Optional<User> findByUserName(String userName);

    boolean existsByUserName(String userName);
}
