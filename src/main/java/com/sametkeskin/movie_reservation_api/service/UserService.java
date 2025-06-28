package com.sametkeskin.movie_reservation_api.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public CustomUserDetailsService loadUserByUsername(String userName) throws NotFoundException {
        User userDetail = userRepository.findByUserName(userName)
                .orElseThrow(() -> new NotFoundException("User not found"));

        return new CustomUserDetailsService(userDetail);
    }

}
