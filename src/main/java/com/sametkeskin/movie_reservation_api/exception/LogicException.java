package com.sametkeskin.movie_reservation_api.exception;

public class LogicException extends RuntimeException {
    public LogicException(String message) {
        super(message, null, false, false);
    }
}
