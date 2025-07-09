package com.sametkeskin.movie_reservation_api.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message, null, false, false);
    }

}
