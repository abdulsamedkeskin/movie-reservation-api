package com.sametkeskin.movie_reservation_api.service;

import java.util.UUID;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.CustomUserDetails;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public CustomUserDetails loadUserByUsername(String userId) throws NotFoundException {
        User userDetail = userRepository.findByUserId(UUID.fromString(userId))
                .orElseThrow(() -> new NotFoundException("User not found"));
        return new CustomUserDetails(userDetail);
    }
}
