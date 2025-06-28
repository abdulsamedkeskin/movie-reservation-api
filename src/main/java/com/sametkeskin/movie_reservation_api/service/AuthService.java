package com.sametkeskin.movie_reservation_api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.sametkeskin.movie_reservation_api.dto.AuthResponse;
import com.sametkeskin.movie_reservation_api.exception.AlreadyExistsException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.repository.UserRepository;
import com.sametkeskin.movie_reservation_api.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Transactional(propagation = Propagation.REQUIRED)
    public AuthResponse createUser(String userName, String userPassword) {
        if (userRepository.existsByUserName((userName))) {
            throw new AlreadyExistsException("User already exists");
        }
        User user = new User();
        user.setUserName(userName);
        user.setUserPassword(passwordEncoder.encode(userPassword));
        userRepository.save(user);
        String jwtToken = jwtUtil.generateToken(userName);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtToken);
        authResponse.setExpiresAt(jwtUtil.extractExpiration(jwtToken));
        return authResponse;
    }

    public AuthResponse loginUser(String userEmail, String userPassword) {
        User user = userRepository.findByUserName((userEmail)).orElse(null);
        if (user == null || !passwordEncoder.matches(userPassword, user.getUserPassword())) {
            throw new NotFoundException("Invalid email or password");
        }
        String jwtToken = jwtUtil.generateToken(userEmail);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtToken);
        authResponse.setExpiresAt(jwtUtil.extractExpiration(jwtToken));
        return authResponse;
    }

}