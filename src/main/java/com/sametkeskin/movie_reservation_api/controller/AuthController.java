package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.AuthRequest;
import com.sametkeskin.movie_reservation_api.dto.AuthResponse;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User user) {
        AuthResponse authResponse = authService.createUser(user.getUserName(), user.getUserPassword());
        return ResponseEntity.status(HttpStatus.CREATED).body(authResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        AuthResponse authResponse = authService.loginUser(authRequest.getUsername(), authRequest.getPassword());
        return ResponseEntity.status(HttpStatus.OK).body(authResponse);
    }

}
