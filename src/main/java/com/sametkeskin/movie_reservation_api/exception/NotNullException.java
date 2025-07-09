package com.sametkeskin.movie_reservation_api.exception;

public class NotNullException extends RuntimeException {
    public NotNullException(String message) {
        super(message, null, false, false);
    }

}