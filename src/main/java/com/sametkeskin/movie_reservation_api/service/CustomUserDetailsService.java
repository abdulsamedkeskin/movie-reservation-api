package com.sametkeskin.movie_reservation_api.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.exception.NotFoundException;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    @Override
    public CustomUserDetailsService loadUserByUsername(String userName) throws NotFoundException {
        return userService.loadUserByUsername(userName);
    }

}
