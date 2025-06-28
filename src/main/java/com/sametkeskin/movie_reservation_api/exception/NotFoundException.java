package com.sametkeskin.movie_reservation_api.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message, null, false, false);
    }
}
