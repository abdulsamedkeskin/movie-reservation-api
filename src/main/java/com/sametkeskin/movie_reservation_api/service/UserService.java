package com.sametkeskin.movie_reservation_api.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByIdEntity(UUID userId) {
        return userRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
}
